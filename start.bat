@echo off
:loop
IF EXIST "apache-maven-3.9.6\bin\mvn.cmd" (
    echo Maven found! Starting Spring Boot...
    call apache-maven-3.9.6\bin\mvn.cmd spring-boot:run
    exit /b
) ELSE (
    echo Waiting for Maven download...
    timeout /t 5 > nul
    goto loop
)
