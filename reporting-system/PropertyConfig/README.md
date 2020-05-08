# Property config

Property config is an app for downloading structure of lime survey questions table and joining with question names (for example question name **ENC_001** with question number **841669X9X121**).
Then all gathered data about structure will be collected in `.properties` file.

### Technology stack

- **Java** as main language,
- **Maven** for downloading dependencies
- **JDBC** for connection to mysql database

# Installation

## Requirements

- **Java** to compile an app on your framework,
- **Maven** for downloading dependencies

## Usage

1. Configure `.properties` file with [this content](./property-info.md)
2. Compile using Maven with:
```terminal
mvn clean install
```
3. Run app with:
```terminal
mvn exec:java
```

# Author:
**Damian Kokot**
