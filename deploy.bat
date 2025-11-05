@echo off
REM MSS Microservices Deployment Script for Windows
REM Author: Claude Code
REM Description: Script to build and deploy all microservices using Docker Compose

echo ==========================================
echo   MSS Microservices Deployment
echo ==========================================
echo.

REM Check if Docker is installed
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Docker is not installed. Please install Docker Desktop first.
    pause
    exit /b 1
)

REM Check if Docker Compose is installed
docker-compose --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Docker Compose is not installed. Please install Docker Compose first.
    pause
    exit /b 1
)

echo [OK] Docker and Docker Compose are installed
echo.

REM Stop existing containers
echo Stopping existing containers...
docker-compose down 2>nul
echo [OK] Stopped existing containers
echo.

REM Ask to remove old images
set /p rebuild="Do you want to remove old images and rebuild from scratch? (y/N): "
if /i "%rebuild%"=="y" (
    echo Removing old images...
    docker-compose down --rmi all 2>nul
    echo [OK] Removed old images
    echo.
)

REM Build and start services
echo Building and starting services...
echo This may take several minutes on first run...
docker-compose up --build -d

REM Wait for services to be ready
echo.
echo Waiting for services to start...
timeout /t 10 /nobreak >nul

REM Check service health
echo.
echo Checking service health...

docker ps | findstr "postgres" >nul 2>&1
if %errorlevel% equ 0 (
    echo [OK] postgres is running on port 5432
) else (
    echo [ERROR] postgres failed to start
)

docker ps | findstr "account-service" >nul 2>&1
if %errorlevel% equ 0 (
    echo [OK] account-service is running on port 8081
) else (
    echo [ERROR] account-service failed to start
)

docker ps | findstr "brand-service" >nul 2>&1
if %errorlevel% equ 0 (
    echo [OK] brand-service is running on port 8082
) else (
    echo [ERROR] brand-service failed to start
)

docker ps | findstr "blindbox-service" >nul 2>&1
if %errorlevel% equ 0 (
    echo [OK] blindbox-service is running on port 8083
) else (
    echo [ERROR] blindbox-service failed to start
)

docker ps | findstr "api-gateway" >nul 2>&1
if %errorlevel% equ 0 (
    echo [OK] api-gateway is running on port 8084
) else (
    echo [ERROR] api-gateway failed to start
)

REM Display information
echo.
echo ==========================================
echo   Deployment Complete!
echo ==========================================
echo.
echo Services are running at:
echo   - PostgreSQL:   http://localhost:5432
echo   - MSAccount:    http://localhost:8081
echo   - MSBrand:      http://localhost:8082
echo   - MSBlindBox:   http://localhost:8083
echo   - API Gateway:  http://localhost:8084
echo.
echo Useful commands:
echo   View logs:          docker-compose logs -f
echo   View logs (service): docker-compose logs -f account-service
echo   Stop services:      docker-compose down
echo   Restart service:    docker-compose restart account-service
echo.
echo [WARNING] To view real-time logs, run: docker-compose logs -f
echo.
pause