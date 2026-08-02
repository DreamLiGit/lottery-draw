@echo off
set "JAVA_HOME=C:\Program Files\Java\jdk-17"
set "PATH=%JAVA_HOME%\bin;%PATH%"
"C:\software\apache-maven-3.8.1-bin\apache-maven-3.8.1\bin\mvn.cmd" -gs "C:\tmp\lottery-maven-settings.xml" -s "C:\tmp\lottery-maven-settings.xml" spring-boot:run
