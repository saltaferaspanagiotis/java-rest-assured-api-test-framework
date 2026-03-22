# Serenity BDD API Test Framework

A Java API test automation framework built with Serenity BDD, Cucumber, and REST Assured, targeting the [Video Game DB API](https://www.videogamedb.uk).

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java (JDK) | 21+ |
| Apache Maven | 3.9+ |
| Git | any recent version |

---

## Clone the Repository

```bash
git clone https://github.com/saltaferaspanagiotis/java-rest-assured-api-test-framework.git
cd java-rest-assured-api-test-framework
```

---

## Project Structure

```
src/
├── main/
│   ├── java/demo/bdd/
│   │   ├── actions/
│   │   │   └── VideoGameAPIActions.java       # REST Assured HTTP calls (CRUD + auth)
│   │   ├── configuration/
│   │   │   ├── SpringConfig.java              # Spring @Configuration and component scan
│   │   │   └── TestConfig.java               # @ConfigurationProperties (baseUrl, credentials)
│   │   ├── enums/
│   │   │   └── ApiPaths.java                 # Enum of API endpoint paths
│   │   ├── questions/
│   │   │   └── VideoGameAPIQuestions.java    # Serenity Questions: assertions on responses
│   │   ├── schemas/
│   │   │   ├── requests/
│   │   │   │   ├── AuthenticationRequest.java
│   │   │   │   └── VideoGameRequest.java
│   │   │   └── responses/
│   │   │       ├── AuthenticationResponse.java
│   │   │       ├── VideoGameResponse.java
│   │   │       └── ErrorResponse.java
│   │   └── utils/
│   │       ├── ScenarioContext.java          # Spring-scoped bean: shared response/token state
│   │       └── FailedRequestFilter.java      # REST Assured filter for failed request logging
│   └── resources/
│       ├── application.yml                   # Root config — imports active profile config
│       └── config/
│           └── application-test.yml          # Profile-specific config (baseUrl, credentials)
└── test/
    ├── java/demo/bdd/
    │   ├── runners/
    │   │   └── TestSuiteRunner.java          # JUnit Platform Suite entry point
    │   └── stepdefinitions/
    │       ├── ConfigStepDefinitions.java    # Base class: Spring DI wiring for step defs
    │       └── VideoGameStepDefinitions.java # Cucumber Given/When/Then implementations
    └── resources/
        ├── features/
        │   └── VideoGameTests.feature        # BDD scenarios
        ├── schemas/
        │   ├── videoGameResponse.json        # JSON Schema for single video game response
        │   ├── videoGameListResponse.json    # JSON Schema for video game list response
        │   └── errorResponse.json            # JSON Schema for failed response 
        └── junit-platform.properties         # Cucumber parallel execution config
```

---

## Spring Profile Configuration

The framework uses Spring Boot profiles to manage environment-specific configuration.

`application.yml` delegates to a profile-specific file at runtime:

```yaml
# src/main/resources/application.yml
spring:
  config:
    import: classpath:config/application-${spring.profiles.active}.yml
```

The active profile must be set when running tests (see [How to Run Tests](#how-to-run-tests)). Currently the only available profile is `test`.

The profile config file (`application-test.yml`) exposes these properties, bound to `TestConfig`:

```yaml
# src/main/resources/config/application-test.yml
baseUrl: https://www.videogamedb.uk:443
authenticatedUser:
  username: admin
  password: ENC(<jasypt-encrypted-value>)
```

To add a new environment, create a new `application-<profile>.yml` under `src/main/resources/config/` and activate it with `-Dspring.profiles.active=<profile>`.

---

## Encryption Configuration

Sensitive values (e.g. passwords) are encrypted using [Jasypt](https://github.com/ulisesbocchio/jasypt-spring-boot) and stored with the `ENC(...)` wrapper in the YAML config.

**Encryptor password:** `Tester123`

### Encrypting a value

> **Prerequisites:** Before running the encrypt command:
>
> 1. Wrap the plaintext value(s) to be encrypted with `DEC(...)` in the target YAML. Jasypt will encrypt only values in this format and replace them with `ENC(...)` ciphertext.
>
>    ```yaml
>    authenticatedUser:
>      password: DEC(my_plaintext_password)
>    ```
>
> 2. Temporarily comment out the profile import line in `src/main/resources/application.yml`. The Jasypt Maven plugin loads the target YAML file directly and will fail if it tries to resolve the Spring profile expression at that point.
>
>    ```yaml
>    spring:
>      config:
>        # import: classpath:config/application-${spring.profiles.active}.yml
>    ```
>
> Restore the import line once encryption is complete.

From the project root (Windows), run:

```cmd
mvn jasypt:encrypt -Djasypt.encryptor.password="Tester123" -Djasypt.plugin.path="file:src/main/resources/config/application-test.yml"
```

All plaintext values in the target YAML will be replaced with `ENC(...)` ciphertext in place.

### Decrypting at runtime

Pass the encryptor password as a system property when running tests:

```
-Djasypt.encryptor.password=Tester123
```

Jasypt automatically decrypts `ENC(...)` values on application startup.

---

## How to Run Tests

### From the IDE

1. Open `TestSuiteRunner.java` in your IDE.
2. Right-click → **Run** (or the run icon in the gutter).
3. Ensure the following VM options are set in the run configuration:
   ```
   -Dspring.profiles.active=test
   -Djasypt.encryptor.password=Tester123
   ```

To filter by tag, uncomment and edit the `@ConfigurationParameter` line in `TestSuiteRunner.java`:

```java
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@VideoGame_01")
```

### From the Command Line (Maven)

Run the full test suite:

```bash
mvn clean verify -Dspring.profiles.active=test -Djasypt.encryptor.password=Tester123
```

Run with a tag filter:

```bash
mvn clean verify -Dspring.profiles.active=test -Djasypt.encryptor.password=Tester123 -Dcucumber.filter.tags="@Positive"
```

> Tests are executed by the `maven-failsafe-plugin` during the `integration-test` phase. The Serenity report is aggregated in `post-integration-test` and checked in `verify`.

---

## Parallel Execution

Parallel execution is configured in `src/test/resources/junit-platform.properties`:

```properties
cucumber.execution.parallel.config.strategy=fixed
cucumber.execution.parallel.config.fixed.parallelism=2
cucumber.execution.parallel.config.fixed.max-pool-size=2
```

To **enable** parallel execution, add the following property to that file (or pass it as a system property):

```properties
cucumber.execution.parallel.enabled=true
```

To run with more workers, increase `parallelism` and `max-pool-size` to match the number of available CPU cores. Each parallel worker opens its own browser instance, so make sure your machine can handle the load.

To **disable** parallel execution (e.g. for debugging), either remove that property or set it to `false`.

## Test Report

After a successful `mvn verify`, Serenity generates a full HTML report:

```
target/site/serenity/index.html
```

Additional report artifacts:

| Path | Description |
|------|-------------|
| `target/site/serenity/index.html` | Main Serenity BDD report |
| `target/cucumber-reports/report.json` | Cucumber JSON report |
| `target/html-reports/report.html` | Cucumber HTML report |
| `target/timeline/` | Serenity timeline view |

Open `target/site/serenity/index.html` in a browser to explore test results, step details, and history.

---

## Feature Coverage

All scenarios are defined in `src/test/resources/features/VideoGameTests.feature`.

| Tag | Scenario | Type |
|-----|----------|------|
| `@VideoGame_01` | Authentication fails with invalid credentials | Negative |
| `@VideoGame_02` | Get all video games returns a list | Positive |
| `@VideoGame_03` | Get video game by valid ID returns correct game | Positive |
| `@VideoGame_04` | Get video game by invalid ID returns 404 | Negative |
| `@VideoGame_05` | Create video game with valid data succeeds | Positive |
| `@VideoGame_06` | Create video game with missing fields returns 400 | Negative |
| `@VideoGame_07` | Create video game from unauthorized user returns 403 | Negative |
| `@VideoGame_08` | Update video game with valid data succeeds | Positive |
| `@VideoGame_09` | Update video game with invalid ID returns 404 | Negative |
| `@VideoGame_10` | Update video game with missing fields returns 400 | Negative |
| `@VideoGame_11` | Update video game from unauthorized user returns 403 | Negative |
| `@VideoGame_12` | Delete video game succeeds | Positive |
| `@VideoGame_13` | Delete video game from unauthorized user returns 403 | Negative |

Tag groups available for filtering: `@Positive`, `@Negative`, `@API`, `@VideoGame`.

---

## Key Parameters Reference

| Parameter | Where to set | Description |
|-----------|-------------|-------------|
| `spring.profiles.active` | `-D` system property | Selects the environment config file (e.g. `test`) |
| `jasypt.encryptor.password` | `-D` system property | Master password for decrypting `ENC(...)` values |
| `cucumber.filter.tags` | `-D` system property | Cucumber tag expression to filter scenarios (e.g. `@Positive`, `@VideoGame_01`) |
