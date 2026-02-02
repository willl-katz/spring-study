# Guia Completo: Spring Boot CLI

## 📋 Índice

1. [Instalação](https://claude.ai/new?incognito#instala%C3%A7%C3%A3o)
2. [Sintaxe Básica](https://claude.ai/new?incognito#sintaxe-b%C3%A1sica)
3. [Parâmetros Disponíveis](https://claude.ai/new?incognito#par%C3%A2metros-dispon%C3%ADveis)
4. [Dependências Comuns](https://claude.ai/new?incognito#depend%C3%AAncias-comuns)
5. [Exemplos Práticos](https://claude.ai/new?incognito#exemplos-pr%C3%A1ticos)
6. [Comandos Úteis](https://claude.ai/new?incognito#comandos-%C3%BAteis)
7. [Executando o Projeto](https://claude.ai/new?incognito#executando-o-projeto)
8. [Alternativas ao Spring CLI](https://claude.ai/new?incognito#alternativas-ao-spring-cli)

---

## Instalação

### Windows (Chocolatey)

```powershell
choco install spring-boot-cli
```

### Windows (Scoop)

```powershell
scoop bucket add extras
scoop install springboot
```

### Linux/macOS (SDKMAN)

```bash
# Instalar SDKMAN
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"

# Instalar Spring Boot CLI
sdk install springboot
```

### macOS (Homebrew)

```bash
brew tap spring-io/tap
brew install spring-boot
```

### Verificar Instalação

```bash
spring --version
```

---

## Sintaxe Básica

```bash
spring init [opções] [nome-do-projeto]
```

### Comando Mínimo

```bash
spring init meu-projeto
```

### Comando Completo

```bash
spring init \
  --type=maven-project \
  --java-version=21 \
  --boot-version=3.2.0 \
  --group-id=com.exemplo \
  --artifact-id=meu-projeto \
  --name=meu-projeto \
  --description="Descrição do projeto" \
  --package-name=com.exemplo.meuprojeto \
  --dependencies=web,data-jpa,mysql \
  meu-projeto
```

---

## Parâmetros Disponíveis

### Estrutura do Projeto

| Parâmetro         | Forma Curta | Descrição            | Valores                                                               |
| ------------------ | ----------- | ---------------------- | --------------------------------------------------------------------- |
| `--type`         | `-t`      | Tipo do projeto        | `maven-project`,`gradle-project`,`maven-build`,`gradle-build` |
| `--language`     | `-l`      | Linguagem              | `java`,`kotlin`,`groovy`                                        |
| `--java-version` | `-j`      | Versão do Java        | `8`,`11`,`17`,`21`,`25`                                     |
| `--boot-version` | `-b`      | Versão do Spring Boot | `3.2.0`,`3.1.5`, etc.                                             |
| `--packaging`    | `-p`      | Tipo de empacotamento  | `jar`,`war`                                                       |

### Identificação do Projeto

| Parâmetro         | Forma Curta | Descrição      | Exemplo             |
| ------------------ | ----------- | ---------------- | ------------------- |
| `--group-id`     | `-g`      | Group ID (Maven) | `com.empresa`     |
| `--artifact-id`  | `-a`      | Artifact ID      | `meu-projeto`     |
| `--name`         | `-n`      | Nome do projeto  | `meu-projeto`     |
| `--description`  | `-d`      | Descrição      | `"API REST"`      |
| `--package-name` |             | Nome do pacote   | `com.empresa.api` |

### Dependências

| Parâmetro         | Forma Curta | Descrição                                   |
| ------------------ | ----------- | --------------------------------------------- |
| `--dependencies` | `-d`      | Lista de dependências separadas por vírgula |

### Saída

| Parâmetro    | Forma Curta | Descrição                      |
| ------------- | ----------- | -------------------------------- |
| `--output`  | `-o`      | Nome do arquivo de saída        |
| `--force`   | `-f`      | Sobrescrever arquivos existentes |
| `--extract` | `-x`      | Extrair o arquivo após download |

---

## Dependências Comuns

### Web e REST

| ID          | Descrição              |
| ----------- | ------------------------ |
| `web`     | Spring MVC + Tomcat      |
| `webflux` | Spring WebFlux (reativo) |
| `jersey`  | JAX-RS com Jersey        |
| `graphql` | Spring GraphQL           |

### Banco de Dados

| ID               | Descrição                 |
| ---------------- | --------------------------- |
| `data-jpa`     | Spring Data JPA             |
| `data-jdbc`    | Spring Data JDBC            |
| `data-mongodb` | Spring Data MongoDB         |
| `data-redis`   | Spring Data Redis           |
| `data-r2dbc`   | Spring Data R2DBC (reativo) |

### Drivers de Banco

| ID             | Descrição               |
| -------------- | ------------------------- |
| `mysql`      | MySQL Driver              |
| `postgresql` | PostgreSQL Driver         |
| `h2`         | H2 Database (em memória) |
| `mariadb`    | MariaDB Driver            |
| `oracle`     | Oracle Driver             |
| `sqlserver`  | SQL Server Driver         |

### Segurança

| ID                         | Descrição            |
| -------------------------- | ---------------------- |
| `security`               | Spring Security        |
| `oauth2-client`          | OAuth2 Client          |
| `oauth2-resource-server` | OAuth2 Resource Server |

### Ferramentas de Desenvolvimento

| ID                          | Descrição                       |
| --------------------------- | --------------------------------- |
| `devtools`                | Spring Boot DevTools (hot reload) |
| `lombok`                  | Lombok (reduz boilerplate)        |
| `configuration-processor` | Processador de configuração     |

### Validação e Documentação

| ID             | Descrição                           |
| -------------- | ------------------------------------- |
| `validation` | Bean Validation (Hibernate Validator) |
| `actuator`   | Spring Boot Actuator (monitoramento)  |

### Mensageria

| ID          | Descrição            |
| ----------- | ---------------------- |
| `amqp`    | Spring AMQP (RabbitMQ) |
| `kafka`   | Spring Kafka           |
| `artemis` | Apache Artemis         |

### Cloud

| ID                      | Descrição             |
| ----------------------- | ----------------------- |
| `cloud-starter`       | Spring Cloud Bootstrap  |
| `cloud-config-client` | Config Client           |
| `cloud-eureka`        | Eureka Discovery Client |
| `cloud-gateway`       | Spring Cloud Gateway    |

### Testes

| ID                    | Descrição           |
| --------------------- | --------------------- |
| `testcontainers`    | Testcontainers        |
| `contract-verifier` | Spring Cloud Contract |

### Templates

| ID             | Descrição |
| -------------- | ----------- |
| `thymeleaf`  | Thymeleaf   |
| `freemarker` | FreeMarker  |
| `mustache`   | Mustache    |

---

## Exemplos Práticos

### 1. API REST Básica

```bash
spring init \
  --type=maven-project \
  --java-version=21 \
  --dependencies=web,lombok,devtools \
  api-rest
```

### 2. API com Banco de Dados MySQL

```bash
spring init \
  --type=maven-project \
  --java-version=21 \
  --dependencies=web,data-jpa,mysql,lombok,validation \
  api-mysql
```

### 3. API com H2 (desenvolvimento)

```bash
spring init \
  --type=maven-project \
  --java-version=25 \
  --name=produtosapi \
  --artifact-id=produtosapi \
  --dependencies=lombok,devtools,web,data-jpa,h2 \
  produtosapi
```

### 4. Microserviço Completo

```bash
spring init \
  --type=maven-project \
  --java-version=21 \
  --dependencies=web,data-jpa,postgresql,security,actuator,lombok,validation \
  microservico
```

### 5. Aplicação Reativa

```bash
spring init \
  --type=maven-project \
  --java-version=21 \
  --dependencies=webflux,data-r2dbc,postgresql,lombok \
  app-reativa
```

### 6. Projeto com Kotlin

```bash
spring init \
  --type=maven-project \
  --language=kotlin \
  --java-version=21 \
  --dependencies=web,data-jpa,h2 \
  kotlin-app
```

### 7. Projeto Gradle

```bash
spring init \
  --type=gradle-project \
  --java-version=21 \
  --dependencies=web,data-jpa,mysql \
  gradle-app
```

### 8. Aplicação Web com Thymeleaf

```bash
spring init \
  --type=maven-project \
  --java-version=21 \
  --dependencies=web,thymeleaf,data-jpa,h2,devtools \
  web-app
```

### 9. API com Segurança e JWT

```bash
spring init \
  --type=maven-project \
  --java-version=21 \
  --dependencies=web,security,oauth2-resource-server,data-jpa,postgresql,lombok,validation \
  api-segura
```

### 10. Projeto com Mensageria

```bash
spring init \
  --type=maven-project \
  --java-version=21 \
  --dependencies=web,amqp,kafka,data-jpa,postgresql \
  mensageria-app
```

---

## Comandos Úteis

### Listar Todas as Dependências Disponíveis

```bash
spring init --list
```

### Ver Ajuda Completa

```bash
spring help init
```

### Gerar como ZIP

```bash
spring init --type=maven-project -d web,data-jpa -o meu-projeto.zip meu-projeto
```

### Forçar Sobrescrita

```bash
spring init --force -d web projeto-existente
```

---

## Executando o Projeto

### Com Maven

```bash
cd meu-projeto

# Executar
./mvnw spring-boot:run

# Ou no Windows
mvnw.cmd spring-boot:run
```

### Com Gradle

```bash
cd meu-projeto

# Executar
./gradlew bootRun

# Ou no Windows
gradlew.bat bootRun
```

### Compilar e Executar JAR

```bash
# Maven
./mvnw clean package
java -jar target/meu-projeto-0.0.1-SNAPSHOT.jar

# Gradle
./gradlew bootJar
java -jar build/libs/meu-projeto-0.0.1-SNAPSHOT.jar
```

### Executar com Perfil Específico

```bash
# Via Maven
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev

# Via JAR
java -jar app.jar --spring.profiles.active=prod

# Via variável de ambiente
SPRING_PROFILES_ACTIVE=dev ./mvnw spring-boot:run
```

### Alterar Porta

```bash
# Via Maven
./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=9090

# Via JAR
java -jar app.jar --server.port=9090
```

### Modo Debug

```bash
./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005"
```

---

## Alternativas ao Spring CLI

### 1. cURL com Spring Initializr

```bash
curl https://start.spring.io/starter.zip \
  -d type=maven-project \
  -d language=java \
  -d javaVersion=21 \
  -d bootVersion=3.2.0 \
  -d groupId=com.exemplo \
  -d artifactId=meu-projeto \
  -d name=meu-projeto \
  -d dependencies=web,data-jpa,mysql \
  -o meu-projeto.zip

unzip meu-projeto.zip
```

### 2. PowerShell (Windows)

```powershell
$params = @{
    Uri = "https://start.spring.io/starter.zip"
    OutFile = "meu-projeto.zip"
    Body = @{
        type = "maven-project"
        language = "java"
        javaVersion = "21"
        groupId = "com.exemplo"
        artifactId = "meu-projeto"
        dependencies = "web,data-jpa,mysql"
    }
}
Invoke-WebRequest @params

Expand-Archive meu-projeto.zip -DestinationPath .
```

### 3. HTTPie

```bash
http https://start.spring.io/starter.zip \
  type==maven-project \
  javaVersion==21 \
  dependencies==web,data-jpa \
  -d -o meu-projeto.zip
```

### 4. Site Spring Initializr

Acesse [https://start.spring.io](https://start.spring.io/) e configure visualmente.

---

## Estrutura de Projeto Gerado

```
meu-projeto/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/exemplo/meuprojeto/
│   │   │       └── MeuProjetoApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       └── templates/
│   └── test/
│       └── java/
│           └── com/exemplo/meuprojeto/
│               └── MeuProjetoApplicationTests.java
├── pom.xml (ou build.gradle)
├── mvnw (ou gradlew)
├── mvnw.cmd (ou gradlew.bat)
└── .gitignore
```

---

## Dicas Finais

1. **Use DevTools** em desenvolvimento para hot reload automático
2. **H2** é ótimo para desenvolvimento rápido sem configurar banco externo
3. **Lombok** reduz muito código boilerplate (getters, setters, constructors)
4. **Actuator** ajuda no monitoramento em produção
5. **Validation** é essencial para validar dados de entrada
6. Sempre verifique as versões compatíveis do Java com a versão do Spring Boot

---

## Referências

* [Spring Initializr](https://start.spring.io/)
* [Documentação Spring Boot](https://docs.spring.io/spring-boot/docs/current/reference/html/)
* [Spring Boot CLI Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/cli.html)
