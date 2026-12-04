@echo off
REM Helper: builds Launcher3 with a clean environment.
REM The machine sets both ANDROID_PREFS_ROOT and ANDROID_USER_HOME, which
REM conflicts inside AGP, so ANDROID_PREFS_ROOT is cleared for this session.
set ANDROID_PREFS_ROOT=
if defined JAVA_HOME (echo Using JAVA_HOME=%JAVA_HOME%) else (set JAVA_HOME=C:\Program Files\Java\jdk-21.0.13.1)
call "%~dp0gradlew.bat" %*
