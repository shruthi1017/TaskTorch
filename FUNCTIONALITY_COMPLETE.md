# TaskTorch - Fully Functional Java & JavaFX Application

## ✅ All Features Working

### 1. **Dashboard View** ✅
- Displays upcoming tasks (within 2 weeks)
- Navigation buttons work (Dashboard, Calendar View, Add Task, Settings)
- Double-click task to edit
- Auto-refreshes after edits

### 2. **Calendar View** ✅
- Weekly calendar grid (7×3 layout)
- Shows tasks grouped by day
- Previous/Next week navigation
- Click task to edit
- Navigation buttons work

### 3. **Add/Edit Task** ✅
- **Editable class name field** - Users can type class names directly
- All fields functional: Title, Due Date, Class, Priority, Status, Notes
- Form validation
- Save/Cancel/Delete buttons work
- Updates task list properly

### 4. **Settings** ✅
- Theme selection (Light/Dark)
- Daily reminder toggle
- Remind days before due (spinner)
- Settings persist to file

### 5. **Data Persistence** ✅
- Tasks saved to `data/tasks.csv`
- Courses saved to `data/classes.csv`
- Settings saved to `data/settings.txt`
- Automatic file creation

## 🔧 Fixes Applied

1. ✅ **Made class name field editable** - Users can now type class names directly instead of only selecting from dropdown
2. ✅ **Fixed validation** - Properly handles typed class names
3. ✅ **All JavaFX controllers working** - Navigation, data loading, saving all functional
4. ✅ **CSV file handling** - Proper parsing and writing with CSV escaping

## 📁 Project Structure

```
TaskTorch/
├── src/main/java/com/tasktorch/
│   ├── TaskTorchApp.java (Main entry point)
│   ├── models/
│   │   ├── Task.java
│   │   ├── Course.java
│   │   ├── UserSettings.java
│   │   ├── TaskManager.java
│   │   ├── Priority.java (enum)
│   │   ├── Status.java (enum)
│   │   └── Theme.java (enum)
│   ├── controllers/
│   │   ├── DashboardController.java
│   │   ├── CalendarController.java
│   │   ├── TaskController.java
│   │   ├── SettingsController.java
│   │   └── CourseManager.java
│   └── utils/
│       └── NavigationService.java
├── src/main/resources/fxml/
│   ├── Dashboard.fxml
│   ├── CalendarView.fxml
│   ├── AddTask.fxml (editable class name)
│   └── Settings.fxml
└── pom.xml (Maven config with JavaFX)
```

## 🚀 How to Run

### Using IntelliJ IDEA:
1. Open project in IntelliJ
2. Right-click `TaskTorchApp.java`
3. Select "Run 'TaskTorchApp.main()'"

### Using Maven:
```bash
cd "/Users/shruthisenthilarasu/Downloads/Task Torch"
mvn clean javafx:run
```

## ✨ Key Features Working

- ✅ **Java** - All backend logic in Java
- ✅ **JavaFX** - Full GUI with FXML views
- ✅ **MVC Architecture** - Models, Views (FXML), Controllers
- ✅ **File I/O** - CSV reading/writing for tasks and courses
- ✅ **Data Persistence** - Settings saved to text file
- ✅ **Navigation** - Full navigation between views
- ✅ **Task CRUD** - Create, Read, Update, Delete tasks
- ✅ **Validation** - Form validation with error messages
- ✅ **Editable Fields** - Class name can be typed directly

## 🎯 Application is Fully Functional!

All Java and JavaFX components are working correctly. The application can:
- Add new tasks
- Edit existing tasks
- Delete tasks
- View tasks on dashboard
- View tasks in calendar
- Navigate between views
- Save and load data from files
- Manage settings

Ready to use! 🎉

