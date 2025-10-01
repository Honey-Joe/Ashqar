# Astronaut Schedule Organizer

A console-based application that helps astronauts organize their daily schedules with CRUD operations for task management.

## Features

- **Add Tasks**: Create new tasks with description, start/end times, and priority levels (1-5)
- **Remove Tasks**: Delete existing tasks by selecting from the list
- **View Tasks**: Display all tasks sorted by start time
- **Priority Management**: Organize tasks by priority levels

## Requirements

- Java 8 or higher
- No external dependencies required

## How to Run

1. **Compile the application:**
   ```bash
   javac *.java
   ```

2. **Run the application:**
   ```bash
   java AstronautScheduler
   ```

## Usage

1. Launch the application
2. Choose from the menu options:
   - **1**: Add a new task
   - **2**: Remove an existing task
   - **3**: View all scheduled tasks
   - **4**: Exit the application

### Adding Tasks

- Enter task description
- Provide start time in HH:MM format (24-hour)
- Provide end time in HH:MM format (24-hour)
- Set priority level (1-5, where 1 is highest priority)

### Example Usage

```
=== Astronaut Schedule Organizer ===

1. Add Task
2. Remove Task
3. View Tasks
4. Exit
Choose option: 1

Description: EVA suit maintenance
Start time (HH:MM): 09:00
End time (HH:MM): 11:30
Priority (1-5): 2
Task added successfully!
```

## File Structure

- `AstronautScheduler.java` - Main application entry point
- `ScheduleManager.java` - Core application logic and user interface
- `Task.java` - Task data model
- `README.md` - Documentation

## Design Principles

- **Minimal Code**: Only essential functionality implemented
- **Clean Architecture**: Separation of concerns between data model and business logic
- **Input Validation**: Robust error handling for user inputs
- **Sorted Display**: Tasks automatically sorted by start time for better organization