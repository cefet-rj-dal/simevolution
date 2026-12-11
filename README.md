<div align="center">

<img src="android/app/src/main/res/mipmap-xxxhdpi/ic_launcher_sim_evolution.png" width="110" alt="Sim Evolution Logo" />

# Sim Evolution

**Simulador educacional de seleção natural e evolução biológica para Android**

Desenvolvido pelo **Data Analytics Lab (DAL) — UFCIRJ** *(anteriormente GPCA / CEFET-RJ)*

[![Google Play](https://img.shields.io/badge/Google%20Play-Download-34A853?style=for-the-badge&logo=google-play&logoColor=white)](https://play.google.com/store/apps/details?id=usuario.app.sim_evolution)
[![Android](https://img.shields.io/badge/Android-API%2024--36-3DDC84?style=for-the-badge&logo=android&logoColor=white)](#stack-técnico)
[![Java](https://img.shields.io/badge/Java-11-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](#stack-técnico)
[![License: MIT](https://img.shields.io/badge/License-MIT-081B6B?style=for-the-badge)](LICENSE)

<br />

<p>
  <img src="android/app/src/main/res/drawable/ave_4422.png" width="66" alt="Verde Bico Grande (AABB)" />
  <img src="android/app/src/main/res/drawable/ave_4421.png" width="66" alt="Verde Bico Pequeno (AABb)" />
  <img src="android/app/src/main/res/drawable/ave_4411.png" width="66" alt="Verde Bico Alicate (AAbb)" />
  <img src="android/app/src/main/res/drawable/ave_4322.png" width="66" alt="Mesclado Bico Grande (AaBB)" />
  <img src="android/app/src/main/res/drawable/ave_4321.png" width="66" alt="Mesclado Bico Pequeno (AaBb)" />
  <img src="android/app/src/main/res/drawable/ave_4311.png" width="66" alt="Mesclado Bico Alicate (Aabb)" />
  <img src="android/app/src/main/res/drawable/ave_3322.png" width="66" alt="Amarelo Bico Grande (aaBB)" />
  <img src="android/app/src/main/res/drawable/ave_3321.png" width="66" alt="Amarelo Bico Pequeno (aaBb)" />
  <img src="android/app/src/main/res/drawable/ave_3311.png" width="66" alt="Amarelo Bico Alicate (aabb)" />
</p>

[📥 Baixar no Google Play](https://play.google.com/store/apps/details?id=usuario.app.sim_evolution) · [🛠️ Guia de Debug](debug.md) · [🚀 Guia de Deploy](deploy.md) · [⚙️ Backend & Experimentos](backend.md)

</div>

---

## Sobre o Projeto

O **Sim Evolution** é um aplicativo educacional gratuito desenvolvido para apoiar o ensino de **seleção natural**, **genética mendeliana** e **evolução biológica**. Os estudantes configuram populações iniciais de aves com **9 combinações de fenótipos** (3 cores de plumagem × 3 formatos de bico) em cenários ambientais pré-definidos (**Floresta** e **Savana**) ou totalmente customizáveis (**Genérico**).

Durante a simulação em tempo real, eventos de **alimentação**, **cruzamento genético** e **predação** alteram a composição populacional, permitindo acompanhar a dinâmica evolutiva em gráficos interativos de sobrevivência.

### Principais Recursos

- **Simulação genética realista:** 9 variações fenotípicas combinando alelos de cor (`AA`, `Aa`, `aa`) e formato de bico (`BB`, `Bb`, `bb`).
- **Três modos de cenário:** *Floresta*, *Savana* e *Genérico* (com ajuste livre de aptidão para camuflagem e alimentação).
- **Gráficos de evolução em tempo real:** acompanhamento histórico da sobrevivência de cada fenótipo via `MPAndroidChart`.
- **Compatível com Android 16 (API 36):** suporte a telas *edge-to-edge* e atualizações em lote no SQLite para simulações fluidas sem travamentos.
- **Privacidade e uso educacional:** gratuito, sem anúncios e sem coleta de dados pessoais.

---

## Onde Baixar

- **Google Play:** [Sim Evolution (`usuario.app.sim_evolution`)](https://play.google.com/store/apps/details?id=usuario.app.sim_evolution)
- **Página do desenvolvedor:** [Data Analytics Lab — Google Play](https://play.google.com/store/apps/developer?id=Data+Analytics+Lab)
- **Requisitos:** Android 7.0 (API 24) ou superior.

---

## Estrutura do Repositório

```text
simevolution/
├── android/                 # Aplicativo Android nativo (Java + Gradle)
│   └── app/src/main/
│       ├── java/usuario/app/sim_evolution/
│       │   ├── activities/  # Telas (Principal, Cenários, Aves, Aptidão, Simulação, Gráfico)
│       │   ├── domain/      # Regras biológicas, genética e repositórios
│       │   ├── model/       # Entidades e DAO SQLite
│       │   └── services/    # Combinação de genótipos, música e diálogos
│       └── res/             # Layouts landscape e ilustrações das 9 variações de aves
├── tomcat/                  # Serviço web dsws para Tomcat 10 (Jakarta EE / Ubuntu 24)
│   ├── dsws/                # Código-fonte Maven (pom.xml + src/ + script.sql)
│   └── deploy/              # dsws.war pronto para deploy (sem credenciais embutidas)
├── experiments/             # Scripts R e dados de análise experimental (analysis.R, .RData, schema.xlsx)
├── debug.md                 # Guia de execução no emulador e depuração (VS Code / CLI)
├── deploy.md                # Guia de build assinado (.aab) e publicação no Google Play
├── backend.md               # Documentação do webservice Tomcat 10 (dsws) e experimentos R
└── LICENSE                  # MIT License
```

---

## Stack Técnico

| Componente | Versão |
| :--- | :--- |
| **Linguagem** | Java 11 (build com JDK 17) |
| **Gradle Wrapper** | `8.11.1` |
| **Android Gradle Plugin (AGP)** | `8.9.1` |
| **Android SDK** | `compileSdk 36` · `targetSdk 36` (Android 16) · `minSdk 24` |
| **Gráficos** | `MPAndroidChart v3.1.0` |
| **Distribuição** | Android App Bundle (`.aab`) com *Google Play App Signing* |

---

## Desenvolvimento e Publicação

- **Executar e depurar localmente:** siga o guia em **[`debug.md`](debug.md)** (emulador Android, `adb`, compilação `assembleDebug` e depuração JDWP).
- **Gerar release e publicar na Play Store:** siga o guia em **[`deploy.md`](deploy.md)** (assinatura via repositório privado de credenciais, `bundleRelease` e checklist do Google Play Console).
- **Webservice Tomcat 10 e Experimentos R:** consulte **[`backend.md`](backend.md)** (`tomcat/dsws`, `tomcat/deploy/dsws.war` e `experiments/`).

---

## Histórico do Projeto

| Período | Marco |
| :--- | :--- |
| **2016 – 2017** | Desenvolvimento inicial no **GPCA / CEFET-RJ** com foco em ensino de evolução e genética; publicação na Google Play Store. |
| **2018 – 2019** | Experimentos educacionais, análises estatísticas em R (`experiments/`) e lançamento da versão `3.1`. |
| **2026 (v2.1.1+)** | Alinhamento com **Android 16 (API 36)** e **Gradle 8.11.1 / AGP 8.9.1**, suporte *edge-to-edge* nos 7 layouts, otimização transacional de SQLite eliminando ANRs durante simulações, migração para **Google Play App Signing** (`.aab`) e modernização do backend `dsws` para **Tomcat 10 (Jakarta EE 6.0)**. |

---

## Desenvolvedores, Pesquisa e Instituição

Projeto desenvolvido na **Escola de Informática e Computação (EIC)** / **Data Analytics Lab (DAL) — UFCIRJ** *(anteriormente GPCA / CEFET-RJ)*.

### Trabalho de Conclusão de Curso (TCC) e Desenvolvimento
- **Título:** *Sim-Evolution: Uma Perspectiva de Apoio ao Aprendizado de Biologia no Ensino Médio através de Simulador Educativo* (2017) — [Página oficial no Portal EIC](https://eic.cefet-rj.br/portal/sim-evolution/).
- **Autores / Desenvolvedores:** **Diego Vaz Caetano**, **Josué Dias Cardoso** e **Luana Guimarães Piani Ferreira**.
- **Orientadores:** Prof. **Leonardo Lignani** e Prof. Dr. **Eduardo Ogasawara** ([GitHub](https://github.com/eogasawara)).

### Laboratório
- **Data Analytics Lab (DAL):** [GitHub Organization (`cefet-rj-dal`)](https://github.com/cefet-rj-dal).

---

## Licença

Distribuído sob a licença **MIT License**. Consulte o arquivo [`LICENSE`](LICENSE) para mais detalhes.
