# Guia de Execução e Debug — Sim Evolution (Android)

Este documento descreve como iniciar o emulador Android, compilar/instalar o aplicativo e executá-lo em modo debug.

## Pré-requisitos

- **JDK 17** (ex.: `C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot`)
- **Android SDK** instalado em `%LOCALAPPDATA%\Android\Sdk` (com `platforms/android-34` e `build-tools/34.0.0`)
- Arquivo `android/local.properties` (ignorado pelo Git) apontando para o SDK:
  ```properties
  sdk.dir=C\:\\Users\\<usuario>\\AppData\\Local\\Android\\Sdk
  ```
- Um AVD (emulador) configurado — nesta máquina, `medium_phone`.

---

## 1. Iniciar o emulador

### Via linha de comando (PowerShell)

Listar os emuladores (AVDs) disponíveis:
```powershell
& "$env:LOCALAPPDATA\Android\Sdk\emulator\emulator.exe" -list-avds
```

Iniciar o emulador `medium_phone`:
```powershell
& "$env:LOCALAPPDATA\Android\Sdk\emulator\emulator.exe" -avd medium_phone
```

Em outro terminal, confirmar se o emulador está online:
```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" devices
```
A saída deve mostrar algo como `emulator-5554   device`.

> **Alternativa:** Também é possível iniciar e espelhar a tela do emulador diretamente pelo painel **Android Device Hub** (clicando em **Start** e depois **Mirror**).

---

## 2. Compilar e rodar o aplicativo

A partir da raiz do repositório, defina o `JAVA_HOME` para o JDK 17 e gere o APK de debug:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot'
Set-Location android
.\gradlew.bat assembleDebug
```

Instalar o APK no emulador:
```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r app\build\outputs\apk\debug\app-debug.apk
```

Abrir o aplicativo no emulador:
```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" shell am start -n usuario.app.sim_evolution/.activities.PrincipalActivity
```

---

## 3. Rodar o aplicativo em modo Debug

### Opção A — Via Android Studio (mais simples para breakpoints)
1. Abra a pasta `android/` no Android Studio.
2. Verifique em **Settings → Build, Execution, Deployment → Build Tools → Gradle** se o **Gradle JDK** está apontando para o **JDK 17**.
3. Selecione o emulador (`medium_phone`) na barra superior.
4. Clique no botão **Debug** (`Shift + F9`).

### Opção B — Via linha de comando (`adb` + `logcat` / JDWP)

1. **Iniciar o app aguardando o debugger (`-D`):**
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" shell am start -D -n usuario.app.sim_evolution/.activities.PrincipalActivity
   ```
2. **Descobrir o PID do processo do app:**
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" shell pidof usuario.app.sim_evolution
   ```
3. **Encaminhar a porta JDWP** (substitua `<PID>` pelo número retornado acima) para conectar um debugger remoto (VS Code / IntelliJ / Android Studio em `localhost:8700`):
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" forward tcp:8700 jdwp:<PID>
   ```
4. **Acompanhar logs do aplicativo em tempo real (`logcat`):**
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" logcat --pid=<PID>
   ```
   Ou filtrar apenas erros/exceções fatais:
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" logcat -s AndroidRuntime:E
   ```
