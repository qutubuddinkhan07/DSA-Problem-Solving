#!/usr/bin/env bash
# Move CodeForces/ into the Maven project so IntelliJ treats it like the rest:
#   CodeForces/800/1374A_Required_Remainder/RequiredRemainder.java
#     -> src/main/java/codeforces/r800/RequiredRemainder.java   (package codeforces.r800)
#   CodeForces/900/1855B_Longest_Divisor_Interval/Main.java
#     -> src/main/java/codeforces/r900/LongestDivisorInterval.java   (Main renamed)
#   CodeForces/.../problem.md
#     -> notes/codeforces/1855B_Longest_Divisor_Interval.md
# Every solution gets an @problem / @link / @rating header so the README grep commands find it.
# Run from the repo root. Safe to undo before committing: git reset --hard HEAD

set -euo pipefail

if [ ! -d .git ] || [ ! -d CodeForces ]; then
  echo "Run this from the root of your DSA repo (where CodeForces/ and .git/ are)." >&2
  exit 1
fi
if [ -n "$(git status --porcelain)" ]; then
  echo "You have uncommitted changes. Run: git add -A && git commit -m \"Save work\"  then run this again." >&2
  exit 1
fi

# git mv when Git tracks the path under that exact name, otherwise plain mv (Windows case issues)
smart_mv() {
  if git ls-files --error-unmatch -- "$1" >/dev/null 2>&1; then git mv "$1" "$2"; else mv "$1" "$2"; fi
}

# "Dalton_the_Teacher" -> "DaltonTheTeacher"
pascal_case() {
  echo "$1" | awk -F'_' '{ for (i = 1; i <= NF; i++) printf "%s", toupper(substr($i,1,1)) substr($i,2) }'
}

# add_header <file> <problem line> <link> <rating>   (skipped if the file already has @problem)
add_header() {
  local f="$1" problem="$2" link="$3" rating="$4"
  grep -q "@problem" "$f" && return
  local header="/*\n * \@problem     $problem\n"
  [ -n "$link" ]   && header+=" * \@link        $link\n"
  header+=" * \@platform    codeforces\n"
  [ -n "$rating" ] && header+=" * \@rating      $rating\n"
  header+=" * \@topic       \n * \@pattern     \n * \@solved      \n * \@revisit     \n */\n"
  # insert right before the first top-level class declaration
  perl -0pi -e "s{^((?:public\\s+)?(?:final\\s+)?class\\s)}{$header\$1}m" "$f"
}

moved=0
for ratingdir in CodeForces/*/; do
  [ -d "$ratingdir" ] || continue
  rating="$(basename "$ratingdir")"
  if [[ "$rating" =~ ^[0-9]+$ ]]; then pkg="r$rating"; rnum="$rating"
  else pkg="$(echo "$rating" | tr '[:upper:]' '[:lower:]' | tr -cd 'a-z0-9')"; rnum=""; fi
  dest="src/main/java/codeforces/$pkg"
  mkdir -p "$dest" notes/codeforces

  for item in "$ratingdir"*; do
    [ -e "$item" ] || continue
    name="$(basename "$item")"

    # A loose .java file directly inside the rating folder (e.g. Div_2/MinMaxGame.java)
    if [ -f "$item" ]; then
      if [[ "$name" == *.java ]]; then
        if [ -e "$dest/$name" ]; then echo "  !! $dest/$name already exists, left $item"; continue; fi
        smart_mv "$item" "$dest/$name"
        add_header "$dest/$name" "CF - $(basename "$name" .java)" "" "$rnum"
        echo "  $item -> $dest/$name"; moved=$((moved+1))
      fi
      continue
    fi

    # A problem folder: 1855B_Longest_Divisor_Interval
    id="${name%%_*}"                       # 1855B
    rest="${name#*_}"                      # Longest_Divisor_Interval
    title="${rest//_/ }"                   # Longest Divisor Interval
    contest="${id%%[A-Za-z]*}"             # 1855
    index="${id#"$contest"}"               # B
    link=""
    [ -n "$contest" ] && [ -n "$index" ] && link="https://codeforces.com/problemset/problem/$contest/$index"
    cls="$(pascal_case "$rest")"
    [[ "$cls" =~ ^[0-9] ]] && cls="Problem$cls"

    for f in "$item"/*; do
      [ -e "$f" ] || continue
      fname="$(basename "$f")"
      if [[ "$fname" == *.java ]]; then
        target="$fname"
        [ "$fname" = "Main.java" ] && target="$cls.java"
        if [ -e "$dest/$target" ]; then echo "  !! $dest/$target already exists, left $f"; continue; fi
        smart_mv "$f" "$dest/$target"
        if [ "$fname" = "Main.java" ]; then
          perl -pi -e "s/\\bMain\\b/$cls/g" "$dest/$target"
        fi
        add_header "$dest/$target" "CF $id - $title" "$link" "$rnum"
        echo "  $f -> $dest/$target"; moved=$((moved+1))
      elif [[ "$fname" == *.md ]]; then
        smart_mv "$f" "notes/codeforces/${name}.md"
        echo "  $f -> notes/codeforces/${name}.md"
      else
        mkdir -p "notes/codeforces/$name"
        smart_mv "$f" "notes/codeforces/$name/"
        echo "  $f -> notes/codeforces/$name/"
      fi
    done
  done
done

echo "== Setting package lines =="
while IFS= read -r -d '' f; do
  pkg="$(dirname "$f" | sed 's#^src/main/java/##; s#/#.#g')"
  if grep -qE '^[[:space:]]*package[[:space:]]' "$f"; then
    perl -pi -e "s/^\\s*package\\s+[^;]+;/package $pkg;/" "$f"
  else
    perl -0pi -e "s/\\A/package $pkg;\\n\\n/" "$f"
  fi
done < <(find src/main/java/codeforces -name '*.java' -print0)

echo "== Checking for duplicate class names in one package =="
dups=0
while IFS= read -r -d '' d; do
  names="$(cat "$d"/*.java 2>/dev/null | grep -oE '^(public |final |abstract )*(class|interface|enum|record)[[:space:]]+[A-Za-z_][A-Za-z0-9_]*' | awk '{print $NF}' | sort | uniq -d || true)"
  for n in $names; do
    echo "  !! class '$n' is declared in more than one file in $d:"
    grep -lE "^(public |final |abstract )*(class|interface|enum|record)[[:space:]]+$n\\b" "$d"/*.java | sed 's/^/       /'
    dups=1
  done
done < <(find src/main/java/codeforces -type d -print0)
[ $dups -eq 0 ] && echo "  none found"

echo "== Checking public class names match file names =="
mism=0
while IFS= read -r -d '' f; do
  pub="$(grep -oE '^public[[:space:]]+(final[[:space:]]+)?class[[:space:]]+[A-Za-z_][A-Za-z0-9_]*' "$f" | awk '{print $NF}' | head -1 || true)"
  if [ -n "$pub" ] && [ "$pub" != "$(basename "$f" .java)" ]; then
    echo "  !! $f declares 'public class $pub' - rename the class to $(basename "$f" .java)"; mism=1
  fi
done < <(find src/main/java/codeforces -name '*.java' -print0)
[ $mism -eq 0 ] && echo "  all match"

find . -mindepth 1 -type d -empty -not -path "./.git*" -delete
git add -A
echo
echo "Done: moved $moved solution(s). Next:"
echo "  1. git status, and fix any !! lines above"
echo "  2. In IntelliJ: Maven tool window -> Reload (circular arrows), then Build -> Build Project"
echo "  3. git rm codeforces.sh   then commit"
echo "Undo everything (before committing):  git reset --hard HEAD"