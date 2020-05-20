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
