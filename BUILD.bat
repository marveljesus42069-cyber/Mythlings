@echo off
cd /d "%~dp0"
echo Building Mythlings... (needs JDK 25; the first run downloads a lot)
call gradlew.bat build > build-log.txt 2>&1
if errorlevel 1 (
  echo BUILD FAILED. Send build-log.txt to Claude.
) else (
  echo DONE. Your mod is in build\libs
)
pause
