# Prerequisites
* Java 11 installed
* Check 
`Build, Execution, Deployment -> Compiler -> Annotation Processors -> Enable Annotation Processing` 
for Intellij to understand Lombok annotations

# Run app
* Natively
    ```bash
    ./gradlew build bootRun
    ```
* In docker
    ```bash
    ./gradlew build docker dockerRun
    ```
    Creates docker image named `papua-admin` and runs it with name `papua-admin`

Visit [http://localhost:8080/sample](http://localhost:8080/sample)
