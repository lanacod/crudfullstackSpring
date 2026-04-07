@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul

echo.
echo ============================================================
echo   INSTALADOR DE DEPENDENCIAS - Cadastro Academico
echo ============================================================
echo.

:: Verifica se esta rodando como Administrador
net session >nul 2>&1
IF %ERRORLEVEL% NEQ 0 (
    echo  ERRO: Execute este script como Administrador.
    echo  Clique com botao direito em instalar.bat e selecione
    echo  "Executar como administrador".
    echo.
    pause
    exit /b 1
)

:: ============================================================
echo [1/5] Verificando Chocolatey...
set "CHOCO_EXE=%ProgramData%\chocolatey\bin\choco.exe"
if exist "%CHOCO_EXE%" (
    set "PATH=%PATH%;%ProgramData%\chocolatey\bin"
)
where choco >nul 2>&1
IF %ERRORLEVEL% NEQ 0 (
    echo  Instalando Chocolatey...
    powershell -NoProfile -ExecutionPolicy Bypass -Command "Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))"
    IF !ERRORLEVEL! NEQ 0 (
        echo  ERRO: Falha ao instalar o Chocolatey.
        pause
        exit /b 1
    )
    call "%ProgramData%\chocolatey\bin\refreshenv.cmd" >nul 2>&1
    if exist "%CHOCO_EXE%" (
        set "PATH=%PATH%;%ProgramData%\chocolatey\bin"
    )
    echo  OK - Chocolatey instalado.
) ELSE (
    echo  OK - Chocolatey ja instalado.
)

:: Garante que o choco esta no PATH mesmo se ja existia
if exist "%CHOCO_EXE%" (
    set "PATH=%PATH%;%ProgramData%\chocolatey\bin"
)

:: ============================================================
echo.
echo [2/5] Verificando Java 17...
java -version > "%TEMP%\java_check.txt" 2>&1
findstr "17\." "%TEMP%\java_check.txt" >nul 2>&1
IF !ERRORLEVEL! NEQ 0 (
    echo  Java 17 nao encontrado. Instalando via Chocolatey...
    "%CHOCO_EXE%" install temurin17 -y
    IF !ERRORLEVEL! NEQ 0 (
        echo  ERRO: Falha ao instalar Java 17.
        pause
        exit /b 1
    )
    call "%ProgramData%\chocolatey\bin\refreshenv.cmd" >nul 2>&1
    echo  OK - Java 17 instalado.
) ELSE (
    echo  OK - Java 17 ja instalado.
)

:: ============================================================
echo.
echo [3/5] Verificando Maven...
where mvn >nul 2>&1
IF !ERRORLEVEL! NEQ 0 (
    echo  Maven nao encontrado. Instalando via Chocolatey...
    "%CHOCO_EXE%" install maven -y
    IF !ERRORLEVEL! NEQ 0 (
        echo  ERRO: Falha ao instalar o Maven.
        pause
        exit /b 1
    )
    call "%ProgramData%\chocolatey\bin\refreshenv.cmd" >nul 2>&1
    echo  OK - Maven instalado.
) ELSE (
    echo  OK - Maven ja instalado.
)

:: ============================================================
echo.
echo [4/5] Verificando Node.js 18...
where node >nul 2>&1
IF !ERRORLEVEL! NEQ 0 (
    echo  Node.js nao encontrado. Instalando Node.js 18 via Chocolatey...
    "%CHOCO_EXE%" install nodejs-lts --version=18.20.4 -y
    IF !ERRORLEVEL! NEQ 0 (
        echo  ERRO: Falha ao instalar o Node.js.
        pause
        exit /b 1
    )
    call "%ProgramData%\chocolatey\bin\refreshenv.cmd" >nul 2>&1
    echo  OK - Node.js instalado.
) ELSE (
    node -v > "%TEMP%\node_check.txt" 2>&1
    findstr /b /c:"v18." "%TEMP%\node_check.txt" >nul 2>&1
    IF !ERRORLEVEL! NEQ 0 (
        echo  Node.js 18 nao encontrado. Atualizando para Node.js 18 via Chocolatey...
        "%CHOCO_EXE%" upgrade nodejs-lts --version=18.20.4 -y --force
        IF !ERRORLEVEL! NEQ 0 (
            echo  ERRO: Falha ao instalar o Node.js 18.
            pause
            exit /b 1
        )
        call "%ProgramData%\chocolatey\bin\refreshenv.cmd" >nul 2>&1
        node -v > "%TEMP%\node_check.txt" 2>&1
        findstr /b /c:"v18." "%TEMP%\node_check.txt" >nul 2>&1
        IF !ERRORLEVEL! NEQ 0 (
            echo  ERRO: Node.js 18 nao foi detectado apos a atualizacao.
            echo  Feche e reabra o terminal e tente novamente.
            pause
            exit /b 1
        )
        echo  OK - Node.js 18 instalado.
    ) ELSE (
        echo  OK - Node.js 18 ja instalado.
    )
)

:: ============================================================
echo.
:: ============================================================
echo.
echo [5/5] Baixando dependencias do projeto...
echo.

echo  -- Backend (Maven) --
pushd backend
mvn install -DskipTests
IF !ERRORLEVEL! NEQ 0 (
    echo  ERRO: Falha ao baixar dependencias do backend.
    popd
    pause
    exit /b 1
)
popd
echo  OK - Dependencias do backend instaladas.

echo.
echo  -- Frontend (npm) --
pushd frontend
IF exist package-lock.json (
    npm ci
) ELSE (
    npm install
)
IF !ERRORLEVEL! NEQ 0 (
    echo  ERRO: Falha ao instalar dependencias do frontend.
    popd
    pause
    exit /b 1
)
popd
echo  OK - Dependencias do frontend instaladas.

echo.
echo ============================================================
echo   TUDO INSTALADO COM SUCESSO!
echo ============================================================
echo   Backend:   cd backend  ^&^& mvn spring-boot:run
echo   Frontend:  cd frontend ^&^& npm start
echo ============================================================
echo.
pause
