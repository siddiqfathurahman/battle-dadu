@echo off
chcp 65001 >nul
title Battle Dadu - Compile & Run

echo ============================================================
echo   BATTLE DADU - Compile ^& Run Script
echo ============================================================

cd /d "%~dp0"

echo [1/2] Mengompilasi semua file Java...
javac -encoding UTF-8 -d bin src\PlayerData.java src\JsonHandler.java src\DiceAnimator.java src\BattleDadu.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Kompilasi gagal! Periksa pesan error di atas.
    pause
    exit /b 1
)

echo [OK] Kompilasi berhasil!
echo.
echo [2/2] Menjalankan program...
echo ============================================================
echo.

java -cp bin BattleDadu

echo.
echo ============================================================
echo   Program selesai dijalankan.
echo ============================================================
pause
