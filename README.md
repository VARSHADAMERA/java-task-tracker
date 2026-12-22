# Java Task Tracker

A command-line Task Tracker application developed using Core Java and Jackson. It allows users to manage daily tasks through simple commands and automatically saves task information in a JSON file.

## Features

- Add new tasks with automatically generated IDs.
- View all available tasks.
- Update task descriptions.
- Delete tasks using task IDs.
- Change task status (`todo`, `in-progress`, `done`).
- Persist task information using JSON.
- Automatically restore tasks when the application restarts.
- Validate user input and handle invalid commands.

## Technologies Used

- Java 25
- Object-Oriented Programming (OOP)
- Collections Framework (`ArrayList`, `Iterator`)
- Jackson Databind
- JSON
- Maven
- IntelliJ IDEA

## Project Structure

```text
TaskTracker/
├── src/
│   └── main.java/
│       ├── Main.java
│       ├── Task.java
│       └── TaskManager.java
├── tasks.json
├── pom.xml
└── README.md
```

## Available Commands

| Command | Description |
|---|---|
| `add "Learn Java"` | Add a task |
| `list` | Display all tasks |
| `update 1 "Learn Spring Boot"` | Update a task |
| `delete 1` | Delete a task |
| `mark-in-progress 1` | Mark a task as in progress |
| `mark-done 1` | Mark a task as completed |

## How It Works

1. The application accepts commands through command-line arguments.
2. TaskManager handles task creation, updates, deletion, and retrieval.
3. Jackson converts Java objects into JSON and JSON back into Java objects.
4. Task information is stored in `tasks.json`.
5. Previously saved tasks are automatically loaded when the application starts.

## Concepts Demonstrated

- Encapsulation and object-oriented programming.
- Java collections and iteration.
- Exception handling.
- File handling.
- JSON serialization and deserialization.
- Command-line argument processing.
- Separation of responsibilities between classes.

## Future Enhancements

- Add task priorities and due dates.
- Filter tasks by status.
- Search tasks by description.
- Add unit tests using JUnit.
- Migrate JSON persistence to PostgreSQL using Spring Boot.


project URL: https://github.com/VARSHADAMERA/java-task-tracker
