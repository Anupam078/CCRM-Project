## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.
# Campus Course & Records Manager (CCRM)

This is a console-based Java application for managing students, courses, and enrollments.

## How to Run
- JDK Version: 23
- Commands:
  1. Navigate to the `src` folder.
  2. Compile: `javac edu/ccrm/cli/App.java`
  3. Run: `java edu.ccrm.cli.App`

---
## Evolution of Java (Short Timeline)
* **1995:** Java 1.0 released by Sun Microsystems.
* **2004:** Java 5 (J2SE 5.0) introduced major features like generics, enums, and annotations.
* **2014:** Java 8 released, introducing Lambdas, Streams API, and a new Date/Time API. This was a revolutionary release.
* **2018:** Faster 6-month release cycle begins with Java 11 (LTS).
* **2021:** Java 17 (LTS) released.
* **Present:** Continuous updates with new features improving performance and syntax.

---
## Java ME vs Java SE vs Java EE
* **Java SE (Standard Edition):** The core Java platform. Used for general-purpose application development on desktops and servers. **This project uses Java SE.**
* **Java EE (Enterprise Edition):** Built on top of Java SE. Adds a vast library of APIs for building large-scale, robust, server-side enterprise applications (e.g., web services, online transaction systems).
* **Java ME (Micro Edition):** A lightweight, stripped-down version of Java for resource-constrained devices like older mobile phones, IoT devices, and smart cards.

---
## Java Architecture: JDK, JRE, JVM
* **JVM (Java Virtual Machine):** The "stage." An abstract machine that executes compiled Java bytecode. It's what allows Java to be "write once, run anywhere."
* **JRE (Java Runtime Environment):** The "stage and crew." Includes the JVM plus the core libraries needed to *run* a Java application.
* **JDK (Java Development Kit):** The "full studio." Includes the JRE plus the tools needed to *develop* Java applications (the compiler `javac`, debugger, etc.).

---
## Setup Screenshots

### Java Version Verification
*(INSERT YOUR `java -version` SCREENSHOT HERE)*

### IDE Project Setup
*(INSERT A SCREENSHOT OF YOUR VS CODE PROJECT STRUCTURE HERE)*

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
