@echo off
rem Compiles the project and packages a runnable jar. Needs a JDK (11 or newer).
cd /d "%~dp0"
if exist out rmdir /s /q out
if exist dist rmdir /s /q dist
mkdir out
mkdir dist
dir /s /b src\*.java > sources.txt
javac --release 11 -d out @sources.txt || exit /b 1
del sources.txt
jar --create --file dist\boda-dispatch.jar --main-class bodasystem.Main -C out . || exit /b 1
echo Built dist\boda-dispatch.jar

