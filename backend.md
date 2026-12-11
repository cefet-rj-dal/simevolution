# Backend e Experimentos — Sim Evolution

Este documento descreve os dois módulos complementares ao aplicativo Android:

1. **`tomcat/` (`dsws`)** — serviço web Jakarta EE 6.0 (Tomcat 10 / Ubuntu 24) para coleta estatística acadêmica de simulações.
2. **`experiments/`** — scripts e dados em R para análise estatística dos experimentos educacionais.

---

## 1. Serviço Web `dsws` (`tomcat/`)

### Estrutura

```text
tomcat/
├── dsws/
│   ├── pom.xml
│   ├── script.sql                     # Schema PostgreSQL (sequência survey_seq, tabelas survey e item)
│   └── src/main/
│       ├── java/
│       │   ├── br/gpca/survey/
│       │   │   ├── Item.java          # Atributo/valor de uma simulação
│       │   │   └── Survey.java        # Modelo JSON enviado pelo aplicativo Android
│       │   └── dsws/dao/
│       │       ├── WSSurvey.java      # Servlet Jakarta EE 6.0 (GET /survey.spring)
│       │       ├── DAO.java           # Gravação em survey e item
│       │       └── DAOConnect.java    # Conexão PostgreSQL via dsws.properties
│       └── webapp/
│           ├── META-INF/MANIFEST.MF
│           └── WEB-INF/
│               ├── web.xml            # Jakarta EE 6.0 (Tomcat 10)
│               └── classes/dsws.properties.example
└── deploy/
    └── dsws.war                       # WAR compilado sem credenciais embutidas
```

### Stack e Dependências

- **Java:** bytecode `--release 11` (compatível com JDK 11/17/21 no Ubuntu 24)
- **Servlet Container:** Apache Tomcat 10+ (**Jakarta EE 6.0** — `jakarta.servlet-api 6.0.0`, `provided`, sem dependência de Spring)
- **Banco de Dados:** PostgreSQL (`org.postgresql:postgresql:42.7.12`)
- **Serialização JSON:** Gson (`com.google.code.gson:gson:2.11.0`)

### Endpoint e Contrato

- **Rota:** `GET /dsws/survey.spring?json=<URL_ENCODED_JSON>`
- **Comportamento:** desserializa o JSON em `Survey`, grava o cabeçalho em `survey` e os parâmetros em `item`, respondendo `1` (`text/plain; charset=UTF-8`). Sem o parâmetro `json`, responde `0` (`200 OK`).

### Configuração de Credenciais (`dsws.properties`)

O arquivo `dsws.properties` **não é versionado** neste repositório público (apenas `dsws.properties.example`). Em tempo de execução, `DAOConnect` procura o arquivo nesta ordem:

1. Propriedade JVM `-Ddsws.properties=/caminho/dsws.properties` ou variável de ambiente `DSWS_PROPERTIES=/caminho/dsws.properties` *(recomendado em produção para sobreviver a redeploys do `.war`)*.
2. Fallback no classpath do WAR: `WEB-INF/classes/dsws.properties`.

### Como compilar o `dsws.war`

```bash
cd tomcat/dsws
mvn clean package
cp target/dsws.war ../deploy/dsws.war
```

### Deploy no Ubuntu 24 com Tomcat 10

```bash
# 1. Copiar o WAR para o Tomcat 10
sudo cp dsws.war /var/lib/tomcat10/webapps/dsws.war

# 2. Aguardar a descompactação e configurar as credenciais reais
cd /var/lib/tomcat10/webapps/dsws/WEB-INF/classes
sudo cp dsws.properties.example dsws.properties
sudo nano dsws.properties   # preencher db.senha
sudo chown tomcat:tomcat dsws.properties
sudo chmod 640 dsws.properties

# 3. Reiniciar o Tomcat 10 e testar
sudo systemctl restart tomcat10
curl -i "http://localhost:8080/dsws/survey.spring"
```

---

## 2. Análise Experimental (`experiments/`)

A pasta `experiments/` concentra os artefatos de análise dos dados educacionais coletados com o Sim Evolution:

- `analysis.R` — script R de análise estatística das simulações.
- `simevolution.RData` — conjunto de dados consolidado para reprodução das análises.
- `schema.xlsx` — dicionário de dados e esquema dos experimentos.

---

> Para o aplicativo Android, consulte [debug.md](debug.md) e [deploy.md](deploy.md).
