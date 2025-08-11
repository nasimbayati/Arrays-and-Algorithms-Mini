@echo off
REM ============================================
REM Build script for arrays-and-algorithms-mini
REM ============================================

if not exist bin mkdir bin

echo Compiling Java files...
javac -d bin src\App.java src\cli\Args.java src\algorithms\ArrayOps.java
if %ERRORLEVEL% neq 0 (
  echo.
  echo Compilation FAILED.
  pause
  exit /b %ERRORLEVEL%
)

echo.
echo Compilation SUCCESSFUL.
echo.
echo Examples:
echo   java -cp bin src.App min 5 2 9 2 4
echo   java -cp bin src.App max 5 2 9 2 4
echo   java -cp bin src.App sum 5 2 9 2 4
echo   java -cp bin src.App sort 5 2 9 2 4
echo   java -cp bin src.App search 9 5 2 9 2 4
pause
