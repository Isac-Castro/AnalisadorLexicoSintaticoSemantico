
#!/bin/bash

set -e

./cleanup.sh

flex="lib/jflex-full-1.9.1.jar"
cup="lib/java-cup-11b.jar"
libs=".:lib/java-cup-11b.jar:lib/java-cup-11b-runtime.jar"

java -jar "$flex" calc.flex
java -jar "$cup" -parser parser -symbols sym calc.cup

javac -cp "$libs" *.java

java -cp "$libs" Main
