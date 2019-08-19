# Prerequisites
* Java 11 installed
* Check 
`Build, Execution, Deployment -> Compiler -> Annotation Processors -> Enable Annotation Processing` 
for Intellij to understand Lombok annotations

# Run app
```bash
./gradlew build bootRun
```
Visit [http://localhost:8080/sample](http://localhost:8080/sample)


# Dockerfile

* You have to move to **/papua/papua-admin** direction
* Build project using command `./gradlew build`
* Generate image by typing `docker build . -f Dockerfile -t papua`
* When running for the first time you have to type `docker run --name papua_cont -p 8080:8080 -t papua`
* To exit container you have to click **CTRL+C**, then type `docker stop papua_cont`
* To run again your container simple type `docker start papua_cont`