# Learning Management System (LMS) CLI Application

A command-line interface application for managing a Learning Management System with support for students and instructors.

## Features

- **User Management**: Register and login as Student or Instructor
- **Student Features**: View and enroll in courses, submit assignments
- **Instructor Features**: Create courses, manage assignments, grade submissions
- **Data Persistence**: Store user and course data

## Prerequisites

- Java Development Kit (JDK) 8 or higher installed
- Java must be added to your system PATH

To verify Java is installed, run:
```bash
java -version
javac -version
```

## Project Structure

```
lms-cli/
├── src/
│   └── com/
│       └── lms/
│           ├── Main.java              # Entry point
│           ├── data/
│           │   └── DataStore.java     # Data management
│           ├── models/                # Domain models
│           │   ├── User.java
│           │   ├── Student.java
│           │   ├── Instructor.java
│           │   ├── Course.java
│           │   └── Assignment.java
│           ├── services/              # Business logic
│           │   ├── UserService.java
│           │   ├── StudentService.java
│           │   ├── InstructorService.java
│           │   └── CourseService.java
│           └── utils/                 # Utility classes
│               ├── ConsoleHelper.java
│               └── InputValidator.java
├── bin/                               # Compiled classes (generated)
├── compile.bat                        # Compilation script
├── run.bat                            # Run script
├── start.bat                          # Quick start (compile + run)
└── README.md                          # This file
```

## How to Run

### Quick Start (Recommended)

The easiest way to run the application is using the all-in-one script:
```bash
start.bat
```

This will automatically compile and run the application in one command.

### Alternative: Compile and Run Separately

#### Step 1: Compile the Project

Run the compilation script:
```bash
compile.bat
```

This will:
- Create a `bin` directory if it doesn't exist
- Compile all Java source files into the `bin` directory
- Display compilation status

#### Step 2: Run the Application

After successful compilation, run:
```bash
run.bat
```

Alternatively, you can compile and run manually:
```bash
# Compile
javac -d bin -sourcepath src src\com\lms\Main.java src\com\lms\data\*.java src\com\lms\models\*.java src\com\lms\services\*.java src\com\lms\utils\*.java

# Run
java -cp bin com.lms.Main
```

## Usage

Once the application starts, you'll see the main menu with options to:
1. **Login** - Login with existing credentials
2. **Register as Student** - Create a new student account
3. **Register as Instructor** - Create a new instructor account
4. **Exit** - Close the application

### Student Features
- View available courses
- Enroll in courses
- View enrolled courses
- View and submit assignments

### Instructor Features
- Create new courses
- View created courses
- Create assignments for courses
- View and grade student submissions

## Troubleshooting

### "javac is not recognized" error
- Ensure JDK is installed
- Add Java bin directory to your system PATH environment variable

### Compilation errors
- Check that all source files are present in the `src` directory
- Ensure you're using Java 8 or higher

### Application won't run
- Make sure you've compiled the project first using `compile.bat`
- Check that the `bin` directory exists and contains compiled `.class` files

## Development

To modify the application:
1. Edit source files in the `src/com/lms/` directory
2. Recompile using `compile.bat`
3. Test your changes by running `run.bat`

## License

This is an educational project for learning purposes.
