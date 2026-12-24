# Student Management System

A simple Java console project.

## Features
- Add a student
- View all students
- Search by student ID
- Delete a student by ID
- Exit

## Run locally
Install Java 17 or later, then run:

```bash
javac Main.java
java Main
```

## Build and run with Docker
From this folder:

```bash
docker build -t student-management .
docker run -it --name student-management student-management
```

To remove the container after exiting:

```bash
docker rm student-management
```

Note: This beginner project stores records in memory. Student records are cleared when the program exits.
