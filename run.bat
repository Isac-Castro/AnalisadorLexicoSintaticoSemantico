
@echo off
call cleanup.bat

set "flex=lib\jflex-full-1.9.1.jar"
set "cup=lib\java-cup-11b.jar"
set "libs=.;lib\java-cup-11b.jar;lib\java-cup-11b-runtime.jar"

java -jar "%flex%" calc.flex
if errorlevel 1 exit /b 1

java -jar "%cup%" -parser parser -symbols sym calc.cup
if errorlevel 1 exit /b 1

javac -cp "%libs%" *.java
if errorlevel 1 exit /b 1

java -cp "%libs%" Main
