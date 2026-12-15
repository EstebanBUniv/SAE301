#!/bin/sh
cd "$(dirname "$0")" || exit 1
mkdir -p class
javac -d class @source/compile.list
cd class && java -cp ".:..${CLASSPATH:+:$CLASSPATH}" source.Controleur
