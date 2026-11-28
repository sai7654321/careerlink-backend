@echo off
title CareerLink Platform Launcher
color 0B
echo ==============================================================================
echo                      CAREERLINK PLATFORM LAUNCHER
echo          Distributed Spring Cloud Microservices + React Frontend
echo ==============================================================================
echo.
echo Starting all backend microservices and modern frontend...
echo.

cd /d "%~dp0"

echo [1/5] Starting AUTH-SERVICE on Port 8081...
start "CareerLink AUTH-SERVICE (8081)" cmd /k "cd /d "%~dp0AUTH-SERVICE" && mvnw.cmd spring-boot:run"

echo [2/5] Starting PROFILE-SERVICE on Port 8082...
start "CareerLink PROFILE-SERVICE (8082)" cmd /k "cd /d "%~dp0PROFILE-SERVICE" && mvnw.cmd spring-boot:run"

echo [3/5] Starting JOB-SERVICE on Port 8083...
start "CareerLink JOB-SERVICE (8083)" cmd /k "cd /d "%~dp0JOB-SERVICE" && mvnw.cmd spring-boot:run"

echo [4/5] Starting APPLICATION-SERVICE on Port 8084...
start "CareerLink APPLICATION-SERVICE (8084)" cmd /k "cd /d "%~dp0APPLICATION-SERVICE" && mvnw.cmd spring-boot:run"

echo [5/5] Starting FRONTEND on Port 3000/3001...
start "CareerLink FRONTEND" cmd /k "cd /d "%~dp0..\FRONT END\frontend_app" && npm run dev"

echo.
echo ==============================================================================
echo   All 4 microservices and frontend launched in separate console windows!
echo   Opening CareerLink in your default browser...
echo ==============================================================================
timeout /t 5 >nul
start http://localhost:3001
pause
