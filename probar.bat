@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"

if not exist out mkdir out
if not exist out-test mkdir out-test

javac -encoding UTF-8 -d out src\tramites\*.java
if errorlevel 1 goto error

javac -encoding UTF-8 -cp out -d out-test test\tramites\*.java
if errorlevel 1 goto error

java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp "out;out-test" tramites.PruebasArbolTramites
goto end

:error
echo.
echo No se pudieron compilar las pruebas.

:end
pause
