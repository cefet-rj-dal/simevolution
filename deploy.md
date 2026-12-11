# Guia de Deploy e Publicação — Sim Evolution Android

Este documento descreve o procedimento padrão para gerar uma nova versão assinada (`.aab`) do aplicativo **Sim Evolution** (`usuario.app.sim_evolution`) e publicá-la no **Google Play Console**.

---

## 1. Pré-requisitos e Toolchain

O projeto segue o mesmo stack unificado do Hanafuda:

- **JDK 17:** `C:\Users\eduar\AppData\Local\Programs\jdk-17\jdk-17.0.21.1+2`
- **Gradle Wrapper:** `8.11.1` (`android/gradle/wrapper/gradle-wrapper.properties`)
- **Android Gradle Plugin (AGP):** `8.9.1` (`android/build.gradle`)
- **Android SDK:** `compileSdk 36`, `targetSdk 36` (Android 16), `minSdk 24` (Android 7.0)
- **Assinatura:** **Assinatura de apps do Google Play** (*Play App Signing*) ativada. A keystore local (`sim-evolution_key.jks`) atua como **chave de upload** e é mantida exclusivamente no repositório privado de credenciais (`C:\Git\eogasawara\develop\android\simevolution`).

> **Segurança:** nunca coloque arquivos `.jks`, `keys.txt`, `output.zip`, `dsws.properties` ou senhas em texto puro neste repositório público.

---

## 2. Checklist antes de gerar o `.aab`

1. **Testar em modo debug no emulador / celular físico** (veja [debug.md](debug.md)), verificando:
   - Layout *edge-to-edge* em modo paisagem no Android 15/16 (`fitsSystemWindows="true"`).
   - Simulação completa (alimentação, cruzamento, predação e tela de gráfico `ChartActivity`) sem travamentos (ANR).
2. **Incrementar a versão** em `android/app/build.gradle`:
   - `versionCode`: número inteiro estritamente maior que a versão anterior enviada ao Play Console (ex.: `4` → `5`).
   - `versionName`: versão legível para o usuário (ex.: `"2.1.1"` → `"2.1.2"`).

---

## 3. Gerar o Android App Bundle (`.aab`) assinado

No PowerShell, a partir da pasta `android/`, informe o caminho da chave de upload (no repositório privado) via propriedades `-P`:

```powershell
cd c:\Git\dal\simevolution\android
$env:JAVA_HOME = 'C:\Users\eduar\AppData\Local\Programs\jdk-17\jdk-17.0.21.1+2'
$env:ANDROID_HOME = 'C:\Users\eduar\AppData\Local\Android\Sdk'

.\gradlew.bat clean bundleRelease `
  -PKEYSTORE_FILE=C:\Git\eogasawara\develop\android\simevolution\sim-evolution_key.jks `
  -PKEYSTORE_PASSWORD=<SENHA_DA_KEYSTORE> `
  -PKEY_ALIAS=sim-evolution_key `
  -PKEY_PASSWORD=<SENHA_DA_CHAVE>
```

O pacote assinado será gerado em:

```text
android\app\build\outputs\bundle\release\app-release.aab
```

### Validação rápida do pacote gerado

```powershell
jarsigner -verify android\app\build\outputs\bundle\release\app-release.aab
Select-String -Path android\app\build\intermediates\merged_manifests\release\processReleaseManifest\AndroidManifest.xml -Pattern "versionCode|versionName|targetSdkVersion|minSdkVersion"
```

---

## 4. Publicação no Google Play Console

1. Acesse o **Google Play Console** e abra o aplicativo **Sim Evolution** (`usuario.app.sim_evolution`).
2. Vá em **Testar e lançar** → **Produção** → **Criar nova versão**.
3. Faça upload de `android\app\build\outputs\bundle\release\app-release.aab`.
4. Confira na tabela: **Tipo** `App bundle`, **SDK de destino** `36`, **Níveis de API** `24 ou superior`.
5. Preencha as **Notas da versão** (`en-US` e `pt-BR`), clique em **Avançar** → **Salvar** → **Visão geral da publicação** → **Enviar mudanças para revisão**.

---

## 5. Deploy do Backend `dsws` (Tomcat 10 — Ubuntu 24)

Consulte [backend.md](backend.md) para o passo a passo completo do `tomcat/deploy/dsws.war` e configuração do `dsws.properties` no Ubuntu 24.
