# Prepare instalator

# Requirements:

- [jdk-11.0.7+10.2 x86](https://adoptopenjdk.net/releases.html?variant=openjdk11&jvmVariant=hotspot#x32_win) - Java Development Kit. By default it can be found in [./bin/jre](./bin/jre)
- compiled jar file named `reporting-system-1.0.jar`
- [launch4j-3.12-win32.exe](https://sourceforge.net/projects/launch4j/files/launch4j-3/3.12/) to prepare .exe file
- [Inno Setup Compiler](https://jrsoftware.org/isdl.php) - (find innosetup-qsp-6.0.5.exe in QuickStart Pack section) creates instalator

# Create executable file

### Requirements in directory to compile

- `/bin/jre` folder with jre/jdk of java 11
- `reporting-system-1.0.jar` with compiled version of java
- `lounchConfig.xml` configuration file of launch4j
- `Solvro.ico` file with icon to project

To create `.exe` file run launch4j app, and select config file, and run:

![](./gif/exec.gif)

Edit `lounchConfig.xml` to set enviroment variable of database.

# Create installator

- `/bin/jre` folder with jre/jdk of java 11
- `reporting-system-1.0.jar` with compiled version of java
- `install-setup.iss` with configuration of Inno Setup Compiler
- `Solvro.ico` file with icon to project

To create `.exe` file run Inno Setup Compiler app, and select config file, like here:

![](./gif/install.gif)
