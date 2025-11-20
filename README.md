# TaskTorch - Homework & Deadline Organizer

TaskTorch is a simple homework and deadline organizer designed to help students manage their schoolwork.

## Team Members
- Jasmine Velasco
- Shruthi Senthilarasu

## Course
Application Programming CS 3443

## Project Structure

This application follows the Model-View-Controller (MVC) architecture:

### Models
- **Task**: Represents homework and assignments with due dates, class name, and notes
- **Course**: Lists the user's courses for color-coding and organization
- **UserSettings**: Saves the user's theme and notification preferences
- **TaskManager**: Handles saving/loading data from CSV files

### Controllers
- **DashboardController**: Loads and filters upcoming tasks for the dashboard
- **CalendarController**: Groups tasks by day for the 7×3 weekly calendar grid
- **TaskController**: Creates, edits, and deletes tasks
- **SettingsController**: Loads/saves user settings, theme selection, and reminders

### Data Files
- `data/tasks.csv`: Stores homework and assignments
- `data/classes.csv`: Lists the user's courses
- `data/settings.txt`: Saves the user's theme and notification preferences

## Requirements
- Java 11 or higher
- JavaFX 17
- Maven (for building)

## Building and Running

### Using Maven:
```bash
# Compile the project
mvn clean compile

# Run the application
mvn javafx:run
```

### Alternative (if JavaFX is in your classpath):
```bash
javac -cp "path/to/javafx/lib/*:." src/main/java/com/tasktorch/**/*.java
java -cp "path/to/javafx/lib/*:." com.tasktorch.TaskTorchApp
```

## Design Choices
- Using CSV files instead of databases for simplicity
- Separating file I/O in TaskManager class
- Using enums for Theme and Priority to prevent magic strings
- MVC architecture for clear separation of concerns

