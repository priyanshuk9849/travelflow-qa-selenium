@echo off
cd /d "%~dp0"
where java >nul 2>nul || (echo Install JDK 17 or later. & exit /b 1)
where mvn >nul 2>nul || (echo Install Maven and add it to PATH. & exit /b 1)
mvn clean test %*
