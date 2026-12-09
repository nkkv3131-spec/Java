@echo off
cd /d "%~dp0"
echo Compiling all Java programs...
javac *.java
if errorlevel 1 (
    echo Compilation failed. Fix the errors above.
    pause
    exit /b 1
)
echo.
echo Running all Java programs one by one.
echo ConsoleInput will ask you to enter your name and age.
echo.
echo ==================== AppendFile ====================
java AppendFile
echo.
echo ==================== CheckExists ====================
java CheckExists
echo.
echo ==================== CheckFileDirectory ====================
java CheckFileDirectory
echo.
echo ==================== CheckPermissions ====================
java CheckPermissions
echo.
echo ==================== CompareFiles ====================
java CompareFiles
echo.
echo ==================== ConsoleInput ====================
java ConsoleInput
echo.
echo ==================== FileSize ====================
java FileSize
echo.
echo ==================== FileToArray ====================
java FileToArray
echo.
echo ==================== FirstThreeLines ====================
java FirstThreeLines
echo.
echo ==================== LastModifiedDate ====================
java LastModifiedDate
echo.
echo ==================== ListFiles ====================
java ListFiles
echo.
echo ==================== LongestWord ====================
java LongestWord
echo.
echo ==================== ReadByteArray ====================
java ReadByteArray
echo.
echo ==================== ReadLineByLine ====================
java ReadLineByLine
echo.
echo ==================== ReadTextFile ====================
java ReadTextFile
echo.
echo ==================== SpecificExtensions ====================
java SpecificExtensions
echo.
echo ==================== StoreFileContent ====================
java StoreFileContent
echo.
echo ==================== WriteReadFile ====================
java WriteReadFile
echo.
echo All programs finished.
pause
