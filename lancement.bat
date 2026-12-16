@echo off
cd /d "%~dp0"
if not exist class mkdir class
javac -encoding UTF-8 -cp "lib/*" -d class @source/compile.list && java -cp "class;.;lib/*" source.Controleur
