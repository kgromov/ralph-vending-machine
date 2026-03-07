@echo off
setlocal enabledelayedexpansion

if "%~1"=="" (
  echo Usage: %~nx0 ^<iterations^>
  exit /b 1
)

set ITERATIONS=%~1

for /l %%i in (1,1,%ITERATIONS%) do (
  echo.
  echo ****************************************
  echo Iteration %%i of %ITERATIONS%
  echo ****************************************

  for /f "delims=" %%r in ('gemini --model gemini-2.5-flash --yolo -p "@GEMINI.md @PRD.md @progress.txt 1. Read progress.txt to see what has been completed. 2. Find the highest-priority incomplete task from PRD.md. 3. Implement that single task. 4. Write unit tests for any code with logic. 5. Verify: ./mvnw compile -q ^&^& ./mvnw test -q 6. If tests pass, git add and commit with a conventional commit message (feat:, fix:, test:, refactor:). 7. Mark the task complete in PRD.md (change [ ] to [x]). 8. Append your progress to progress.txt with what you completed. 9. If ALL tasks in PRD.md are complete, output ^<promise^>COMPLETE^</promise^>. ONLY WORK ON ONE TASK PER ITERATION."') do (
    set RESULT=%%r
    echo %%r
  )

  echo !RESULT! | findstr /c:"<promise>COMPLETE</promise>" >nul
  if !errorlevel! == 0 (
    echo.
    echo All PRD tasks complete after %%i iterations!
    exit /b 0
  )
)

echo.
echo Warning: Reached %ITERATIONS% iterations. PRD may not be complete.
endlocal