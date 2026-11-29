@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"

if not exist out mkdir out

javac -encoding UTF-8 -d out src\tramites\*.java
if errorlevel 1 goto error

java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp out tramites.Main
goto end

:error
echo.
echo No se pudo compilar. Verifica que el JDK este instalado y en el PATH.

:end
pause
