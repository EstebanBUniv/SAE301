@echo off
cd /d "%~dp0" || exit /b 1

if not exist class mkdir class

javac -d class @source/compile.list || exit /b 1

java -cp "class;.;%CLASSPATH%" source.Controleur
