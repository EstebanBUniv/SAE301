#!/bin/sh
cd "$(dirname "$0")" || exit 1
mkdir -p class
javac -encoding UTF-8 -cp "lib/*" -d class @source/compile.list && java -cp "class:.:lib/*" source.Controleur
