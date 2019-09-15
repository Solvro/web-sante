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


# MySQL Changes

## Locally H2
To run locally application with H2 database you can easily boot it in your IDE  

## Locally MySQL
Firstly you have to run database, you can do it by `docker-compose up db` command. Then you have to run your application in **dev** profile. \
You can do this in a few ways:
* Move to the `papua/papua-admin/` directory run `./gradlew build` command then move to `/build/libs/` directory and run `java -jar papua-admin-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev`
* You can go to the `application.yml` file type there `spring.profiles.active` and after column sign type `dev` with a space before. Then you can run your application via IDE (**MAKE SURE TO DELETE IT IF YOU WANT TO USE H2 DATABASE**)
* You can simple go to the `papua/papua-admin/` directory and run `./gradlew bootRunDev` command

## On Remote
Every push/merge to master runs project on remote server with MySQL