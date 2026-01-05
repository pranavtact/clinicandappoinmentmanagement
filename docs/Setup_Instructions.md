# Setup Instructions for MediTrack

## Prerequisites

### 1. Java Development Kit (JDK)

#### Download and Install JDK
1. Visit [Oracle JDK Downloads](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
2. Download JDK 11 or higher (Recommended: JDK 17 LTS)
3. Run the installer

**Windows:**
- Download `.exe` installer
- Run installer with default settings
- JDK typically installs to: `C:\Program Files\Java\jdk-17`

#### Verify Installation

Open terminal/command prompt and run:
```bash
java -version
javac -version
```

Expected output:
```
java version "17.0.x"
Java(TM) SE Runtime Environment (build 17.0.x)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.x)
```

---

### 2. Set JAVA_HOME Environment Variable

#### Windows:
1. Right-click "This PC" → Properties → Advanced System Settings
2. Click "Environment Variables"
3. Under System Variables, click "New"
4. Variable Name: `JAVA_HOME`
5. Variable Value: `C:\Program Files\Java\jdk-17` (your JDK path)
6. Edit `Path` variable, add: `%JAVA_HOME%\bin`

**Screenshot Placeholder:**
```
![alt text](image.png)
```


### 3. Apache Maven (Optional but Recommended)

#### Install Maven

**Windows:**
1. Download from [Maven Downloads](https://maven.apache.org/download.cgi)
2. Extract to `C:\Program Files\Apache\maven`
3. Add to PATH: `C:\Program Files\Apache\maven\bin`

## Project Setup

### 1. Clone/Download Project

```bash


#  download and extract ZIP
```

### 2. Project Structure

```
meditrack/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/airtribe/meditrack/
│   │   │       ├── Main.java
│   │   │       ├── constants/
│   │   │       ├── entity/
│   │   │       ├── service/
│   │   │       ├── util/
│   │   │       ├── exception/
│   │   │       ├── interfaces/
│   │   │       └── test/
│   │   └── resources/
│   └── test/TestRunner.java
```

---

## Compilation & Execution

### Method 1: Using Maven (Recommended)

#### Compile the Project:
```bash
cd meditrack
mvn clean compile
```

#### Run Main Application:
```bash
mvn exec:java -Dexec.mainClass="com.airtribe.meditrack.Main"
```

#### Run Tests:
```bash
mvn exec:java -Dexec.mainClass="com.airtribe.meditrack.test.TestRunner"
```

#### Package as JAR:
```bash
mvn clean package
```

This creates `target/meditrack-1.0-SNAPSHOT.jar`

#### Run JAR:
```bash
java -jar target/meditrack-1.0-SNAPSHOT.jar
```
---

## Screenshots

### 1. Java Installation Verification
```
![alt text](image-1.png)
```
