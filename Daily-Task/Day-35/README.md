# Day 35: SonarQube and mutation checks

A small in-memory Books API with service tests for CRUD behavior.

## Run tests

```shell
mvn test
```

## Scan with local SonarQube

Start SonarQube Community Build and create an analysis token:

```shell
docker run -d --name day35-sonarqube -p 9000:9000 sonarqube:community
```

Set `SONAR_TOKEN` and run the scan:

```shell
mvn clean verify sonar:sonar -Dsonar.token=$env:SONAR_TOKEN
```

The project is configured to scan `http://localhost:9000`.
