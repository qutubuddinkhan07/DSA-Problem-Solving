#!/usr/bin/env bash
# Reorganize DSA-Problem-Solving into a Maven project:
#   src/main/java/<platform>/<topic>/Problem.java   (solutions)
#   src/test/java/<platform>/<topic>/ProblemTest.java (JUnit tests)
#   notes/<platform>/                                 (md notes, dry-run images)
#   CodeForces/                                       (stdin/stdout solutions, kept as is)
# Run from the repo root (the folder that has readme.md). Uses `git mv` so file history is kept.
# Safe to re-run: missing sources are skipped.

set -euo pipefail

if [ ! -d .git ] || [ ! -d LeetCode ]; then
  echo "Run this from the root of your DSA repo (where LeetCode/ and .git/ are)." >&2
  exit 1
fi

if [ -n "$(git status --porcelain)" ]; then
  echo "You have uncommitted changes. Commit or stash them first, so you can undo this easily." >&2
  exit 1
fi

# smart_mv <source> <destination>
# Uses `git mv` when Git tracks the source under that exact name, otherwise a plain `mv`
# (happens on Windows when a folder's upper/lower case changed, or a file is untracked/ignored).
# `git add -A` at the end records plain moves too.
smart_mv() {
  if git ls-files --error-unmatch -- "$1" >/dev/null 2>&1; then
    git mv "$1" "$2"
  else
    if [ -d "$2" ] && [ -e "$2/$(basename "$1")" ]; then
      echo "  !! $2/$(basename "$1") already exists, left $1 where it is"; return
    fi
    mv "$1" "$2"
  fi
}

# mv_file <source> <destination-folder>
mv_file() {
  local src="$1" dest="$2"
  if [ ! -e "$src" ]; then echo "  skip (not found): $src"; return; fi
  mkdir -p "$dest"
  smart_mv "$src" "$dest/"
  echo "  $src -> $dest/"
}

# mv_all <source-folder> <destination-folder>   (moves every file/folder inside)
mv_all() {
  local src="$1" dest="$2"
  [ -d "$src" ] || { echo "  skip (not found): $src"; return; }
  mkdir -p "$dest"
  for f in "$src"/*; do
    [ -e "$f" ] || continue
    smart_mv "$f" "$dest/"
    echo "  $f -> $dest/"
  done
}

# rename_java <old path> <new path>   (renames file AND the class name inside it)
rename_java() {
  local old="$1" new="$2"
  [ -e "$old" ] || { echo "  skip (not found): $old"; return; }
  mkdir -p "$(dirname "$new")"
  smart_mv "$old" "$new"
  local oldname newname
  oldname="$(basename "$old" .java)"
  newname="$(basename "$new" .java)"
  # Only touch the class name if the old name was a valid Java identifier
  if [[ "$oldname" =~ ^[A-Za-z_][A-Za-z0-9_]*$ ]]; then
    perl -pi -e "s/\\b\Q$oldname\E\\b/$newname/g" "$new"
  fi
  echo "  $old -> $new"
}

# rename_dir <old> <new>
rename_dir() {
  [ -e "$1" ] || { echo "  skip (not found): $1"; return; }
  mkdir -p "$(dirname "$2")"
  smart_mv "$1" "$2"
  echo "  $1 -> $2"
}

echo "== Renaming GeekForGeeks -> GeeksforGeeks =="
rename_dir GeekForGeeks GeeksforGeeks

############################################
echo "== LeetCode =="
L=LeetCode

# Arrays/hashing: some of these are not hashing problems
H=$L/Arrays/hashing
mv_file $H/Subsets.java                                   $L/Recursion
mv_file $H/ValidParentheses.java                          $L/Stack
mv_file $H/SingleNumber.java                              $L/BitManipulation
mv_file $H/RangeSumQuery.java                             $L/PrefixSum
mv_file $H/SubsequencesSatisfyGivenSum.java               $L/TwoPointers
mv_file $H/MissingNumber.java                             $L/Arrays
mv_file $H/MajorityElement.java                           $L/Arrays
mv_file $H/MaximumSubarray.java                           $L/Arrays
mv_file $H/ApplyOperationstoanArray.java                  $L/Arrays
mv_file $H/ProductofArrayExceptSelf.java                  $L/Arrays
mv_file $H/ValidAnagram.java                              $L/Hashing
mv_file $H/GroupAnagrams.java                             $L/Hashing
mv_file $H/ContainsDuplicate.java                         $L/Hashing
mv_file $H/LongestPalindrome.java                         $L/Hashing
mv_file $H/ThreeFibonacciSum.java                         $L/Hashing
mv_file $H/MostFrequentEvenElement.java                   $L/Hashing
mv_file $H/SortArraybyIncreasingFrequency.java            $L/Hashing
mv_file $H/FindValidPairofAdjacentDigitsinString.java     $L/Hashing
mv_file $H/FindResultantArrayAfterRemovingAnagrams.java   $L/Hashing
mv_file $H/CountNumberofPairsWithAbsoluteDifferenceK.java $L/Hashing
mv_all  $H/Materials                                      $L/Notes

mv_all  $L/Arrays/prefixSum                               $L/PrefixSum
mv_all  $L/Arrays/FAQs_medium                             $L/Arrays

F=$L/Arrays/fundamentals
mv_file $F/RotateArray.java                               $L/Arrays
mv_file $F/MaxConsecutiveOnes.java                        $L/Arrays
mv_file $F/PerfectNumber.java                             $L/Math
mv_file $F/IntersectionofTwoArrays.java                   $L/Hashing
mv_file $F/ReverseVowelsofaString.java                    $L/TwoPointers
mv_file $F/FaultyKeyboard.java                            $L/Strings
mv_file $F/ReverseStringII.java                           $L/Strings
mv_file $F/ReverseWordsinaStringIII.java                  $L/Strings

mv_file $L/Arrays/CheckifAllAsAppearsBeforeAllBs.java     $L/Strings

mv_file $L/String/ValidPalindrome.java                    $L/TwoPointers
mv_file $L/String/GenerateParentheses.java                $L/Recursion
mv_all  $L/String                                         $L/Strings

mv_file $L/Recursion/ValidSudoku.java                     $L/Hashing

rename_java "$L/LinkedList/Copy LinkedList With Random Pointer.java" \
            "$L/LinkedList/CopyListWithRandomPointer.java"

mv_all  "$L/Reading Materials"                            $L/Notes

############################################
echo "== Strivers =="
S=Strivers

# Duplicate ArmstrongNumber: remove only if it is identical to the one in Math/
DUP=$S/Arrays/FAQs_medium/ArmstrongNumber.java
if [ -e "$DUP" ]; then
  if cmp -s "$DUP" $S/Math/ArmstrongNumber.java; then
    git rm -q "$DUP"; echo "  removed identical duplicate: $DUP"
  else
    rename_java "$DUP" $S/Math/ArmstrongNumberV2.java
    echo "  !! the two ArmstrongNumber files differ - kept both, check $S/Math/ArmstrongNumberV2.java"
  fi
fi
mv_all  $S/Arrays/FAQs_medium                             $S/Arrays

rename_java $S/Arrays/fundamentals/UnionofTwoSsortedArrays.java \
            $S/Arrays/UnionofTwoSortedArrays.java
mv_all  $S/Arrays/fundamentals                            $S/Arrays

mv_all  $S/RecursionPlaylist/Subsequence                  $S/Recursion
mv_all  $S/BeginnerProblems/basicHashing                  $S/Hashing
mv_all  $S/BeginnerProblems/basicStrings                  $S/Strings
mv_all  $S/BeginnerProblems/basicRecursion                $S/Recursion

############################################
echo "== GeeksforGeeks =="
G=GeeksforGeeks
mv_all  $G/Bit                                            $G/BitManipulation
mv_all  $G/Arrays/FAQs_medium                             $G/Arrays
mv_all  $G/SortingTechniques                              $G/Sorting

############################################
echo "== CodeForces (only fixing names; layout already good) =="
C=CodeForces
rename_dir "$C/900/1875A_Jellyfish and Undertable" "$C/900/1875A_Jellyfish_and_Undertable"
rename_dir "$C/900/1543A_Exciting_Beths"            "$C/900/1543A_Exciting_Bets"

############################################
# git mv leaves the emptied folders behind; clear them before converting
find . -mindepth 1 -type d -empty -not -path "./.git*" -delete

echo "== Converting to Maven layout =="
# Platform folder -> lowercase Java package name

for platform in LeetCode Strivers GeeksforGeeks; do
  [ -d "$platform" ] || continue
  case "$platform" in
    LeetCode) p=leetcode ;; Strivers) p=strivers ;; GeeksforGeeks) p=gfg ;;
  esac
  for topicdir in "$platform"/*/; do
    [ -d "$topicdir" ] || continue
    topic="$(basename "$topicdir")"
    if [ "$topic" = "Notes" ]; then
      mv_all "$platform/$topic" "notes/$p"
    else
      mv_all "$platform/$topic" "src/main/java/$p/$(echo "$topic" | tr '[:upper:]' '[:lower:]')"
    fi
  done
done

echo "== Setting the package line of every solution to match its folder =="
count=0
while IFS= read -r -d '' f; do
  pkg="$(dirname "$f" | sed 's#^src/main/java/##; s#/#.#g')"
  if grep -qE '^[[:space:]]*package[[:space:]]' "$f"; then
    perl -pi -e "s/^\\s*package\\s+[^;]+;/package $pkg;/" "$f"
  else
    perl -0pi -e "s/\\A/package $pkg;\\n\\n/" "$f"
  fi
  count=$((count+1))
done < <(find src/main/java -name '*.java' -print0)
echo "  $count file(s) updated"

echo "== Checking for two classes with the same name in one package =="
# e.g. two files in leetcode/arrays that both declare 'class Solution' will not compile together
dups=0
while IFS= read -r -d '' d; do
  names="$(cat "$d"/*.java 2>/dev/null | grep -oE '^(public |final |abstract )*(class|interface|enum|record)[[:space:]]+[A-Za-z_][A-Za-z0-9_]*' | awk '{print $NF}' | sort | uniq -d || true)"
  if [ -n "$names" ]; then
    for n in $names; do
      echo "  !! class '$n' is declared more than once in $d:"
      grep -lE "^(public |final |abstract )*(class|interface|enum|record)[[:space:]]+$n\\b" "$d"/*.java | sed 's/^/       /'
      dups=1
    done
  fi
done < <(find src/main/java -type d -print0)
[ $dups -eq 0 ] && echo "  none found"

echo "== Checking that each public class name matches its file name =="
mism=0
while IFS= read -r -d '' f; do
  pub="$(grep -oE '^public[[:space:]]+(final[[:space:]]+|abstract[[:space:]]+)?(class|interface|enum|record)[[:space:]]+[A-Za-z_][A-Za-z0-9_]*' "$f" | awk '{print $NF}' | head -1 || true)"
  if [ -n "$pub" ] && [ "$pub" != "$(basename "$f" .java)" ]; then
    echo "  !! $f declares 'public class $pub' - rename the class to $(basename "$f" .java)"
    mism=1
  fi
done < <(find src/main/java -name '*.java' -print0)
[ $mism -eq 0 ] && echo "  all match"

echo "== Creating pom.xml =="
if [ ! -e pom.xml ]; then
cat > pom.xml <<'POM'
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.qutubuddin</groupId>
    <artifactId>dsa-problem-solving</artifactId>
    <version>1.0-SNAPSHOT</version>
    <name>DSA Problem Solving</name>

    <properties>
        <!-- Change 17 to the Java version you have installed (java -version) -->
        <maven.compiler.release>17</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <junit.version>5.11.3</junit.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>${junit.version}</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.13.0</version>
            </plugin>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>3.5.2</version>
            </plugin>
        </plugins>
    </build>
</project>
POM
  echo "  created pom.xml"
else
  echo "  pom.xml already exists, left it alone"
fi
mkdir -p src/test/java
touch src/test/java/.gitkeep

echo "== Updating .gitignore =="
touch .gitignore
for line in "target/" ".idea/" "*.iml" "out/"; do
  grep -qxF "$line" .gitignore || { echo "$line" >> .gitignore; echo "  added $line"; }
done

echo "== Removing old IntelliJ project files (they hold the old source-folder setup) =="
git rm -r -q --cached --ignore-unmatch .idea >/dev/null 2>&1 || true
git ls-files -- '*.iml' | while IFS= read -r f; do git rm -q --cached "$f"; done
rm -rf .idea ./*.iml out

echo "== Removing empty folders =="
find . -mindepth 1 -type d -empty -not -path "./.git*" -print -delete

git add -A
echo
echo "Done. Next:"
echo "  1. git status                      (review)"
echo "  2. mvn compile                     (or open pom.xml in IntelliJ and Build)"
echo "  3. git commit -m \"Convert to Maven project, flat topic folders\""
echo "Undo everything (before committing):  git reset --hard HEAD"