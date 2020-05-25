# Reporting system

Reporting system is a part of Solvro Sante. This part is responsible for downloading data from the server, creating markdown temporary files to export them to PDF. It uses: 

- `Java` v.11.0.4 as a main language, 
- `Maven` v.4.0.0 for downloading dependencies,
- `JDBC` v.5.1.48 to connect with the database, 
- `JavaFX` v.11 for desktop app
- `PdfConverter` v.1.0 tool for translating markdown file to PDF

## How it works?

In the desktop app the user selects info about area, report type, and date for output report. After that system downloads data from the server, creates temporary markdown file and after choosing path for PDF file it creates ready report in selected directory with *NodeJs* app [PdfConverter](../PdfConverter/README.md).

# Installation 

## Requirements

- *Java* v.11.0.4 to compile an app,
- *Maven* v.4.0.0 for downloading dependencies

## Usage

1. Generate database schema with [Property Config](../PropertyConfig/README.md) tool. The result will be in `dbConfig.properties` file.
2. Define `.properties` file where `pom.xml` file is. 
   1. **Default configuration**:
      - Add `dbConfig.properties` file to this directory
      - Add `config.properties` file with this [properties](./property-info.md)
      - Run:
      ```terminal
      mvn clean install 
      ```
   2. **Custom configuration:**
      - Add `<dbConfigName>.properties` file to this directory
      - Add `<configName>.properties` file with this [properties](./property-info.md)
      - Run:
      ```terminal
      mvn clean install -P custom -D configFile="configName" -D dbConfigFile="dbConfigName"
      ```
3. After configuration and compiling step run project with:
```terminal
mvn exec:java
```

# Generating output jar file

To generate output file, just run:
```terminal
mvn clean install -P production
```
This will generate fully working `.jar` file with full list of dependencies in `target` directory named:

```
reporting-system-1.0-SNAPSHOT-jar-with-dependencies.jar
```

### To run jar file type:

```$xslt
java -jar reporting-system-1.0-SNAPSHOT-jar-with-dependencies.jar
```

# Authors

- **Kuba Maciążek** - developer
- **Damian Kokot** - developer
