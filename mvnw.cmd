@REM ----------------------------------------------------------------------------
@REM Maven Start Up Batch script
@REM
@REM Required ENV vars:
@REM   JAVA_HOME - location of a JDK home dir
@REM Optional ENV vars:
@REM   MAVEN_BATCH_ECHO - set to 'on' to enable the echoing of the batch commands
@REM   MAVEN_BATCH_PAUSE - set to 'on' to wait for key stroke before ending
@REM   MAVEN_OPTS - parameters passed to the Java VM when running Maven
@REM     e.g. to debug Maven itself, use
@REM       set MAVEN_OPTS=-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=y,address=8000
@REM   MAVEN_SKIP_RC - flag to disable loading of mavenrc files
@REM ----------------------------------------------------------------------------

@IF "%MAVEN_BATCH_ECHO%" == "on"  echo %MAVEN_BATCH_ECHO%

@REM Set to local environment
@SET "MAVEN_PROJECTBASEDIR=%~dp0"

@REM Find JAVA_HOME
@IF NOT "%JAVA_HOME%" == "" goto OkJHome

@echo.
@echo Error: JAVA_HOME not found in your environment. >&2
@echo Please set the JAVA_HOME variable to match the location of your Java installation. >&2
@echo.
@goto error

:OkJHome
@IF EXIST "%JAVA_HOME%\bin\java.exe" goto init

@echo.
@echo Error: JAVA_HOME is set to an invalid directory. >&2
@echo JAVA_HOME = "%JAVA_HOME%" >&2
@echo Please set the JAVA_HOME variable in your environment to match the location of your Java installation. >&2
@echo.
@goto error

:init
@SET "WRAPPER_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar"
@SET "WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain"
@SET "DOWNLOAD_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"

@IF EXIST "%WRAPPER_JAR%" (
    goto execute
)

@echo Downloading Maven Wrapper...
powershell -Command "&{ [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; (New-Object System.Net.WebClient).DownloadFile('%DOWNLOAD_URL%', '%WRAPPER_JAR%') }"

:execute
@"%JAVA_HOME%\bin\java.exe" -classpath "%WRAPPER_JAR%" "-Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR%" %WRAPPER_LAUNCHER% %MAVEN_CONFIG% %*

:error
@REM Exit with error code
EXIT /B 1
