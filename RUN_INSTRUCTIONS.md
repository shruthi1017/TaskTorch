# How to Run TaskTorch

## Option 1: Using the Run Script (Easiest)

1. Open Terminal
2. Navigate to the project directory:
   ```bash
   cd "/Users/shruthisenthilarasu/Downloads/Task Torch"
   ```
3. Make the script executable:
   ```bash
   chmod +x run.sh
   ```
4. Run the script:
   ```bash
   ./run.sh
   ```

## Option 2: Using Maven Directly

1. Open Terminal
2. Navigate to the project directory:
   ```bash
   cd "/Users/shruthisenthilarasu/Downloads/Task Torch"
   ```
3. Clean and compile:
   ```bash
   mvn clean compile
   ```
4. Run the application:
   ```bash
   mvn javafx:run
   ```

## Option 3: Using an IDE (IntelliJ IDEA / Eclipse)

### IntelliJ IDEA:
1. Open IntelliJ IDEA
2. File → Open → Select the "Task Torch" folder in Downloads
3. Wait for Maven to sync dependencies
4. Right-click on `TaskTorchApp.java` in `src/main/java/com/tasktorch/`
5. Select "Run 'TaskTorchApp.main()'"

### Eclipse:
1. Open Eclipse
2. File → Import → Existing Maven Projects
3. Browse to `/Users/shruthisenthilarasu/Downloads/Task Torch`
4. Click Finish
5. Right-click on the project → Run As → Java Application
6. Select `TaskTorchApp`

## Requirements

- **Java 11 or higher** (JDK)
  - Check with: `java -version`
  - Download from: https://adoptium.net/

- **Maven 3.6+**
  - Check with: `mvn --version`
  - Install with Homebrew: `brew install maven`
  - Or download from: https://maven.apache.org/download.cgi

## Troubleshooting

### "Maven not found"
- Install Maven using Homebrew: `brew install maven`
- Or add Maven to your PATH

### "Java not found"
- Install Java JDK 11+ from https://adoptium.net/
- Make sure JAVA_HOME is set correctly

### "JavaFX runtime components are missing"
- This should be handled automatically by Maven dependencies
- If issues persist, try: `mvn clean install` then `mvn javafx:run`

### Application window doesn't appear
- Check if any error messages appear in the terminal
- Make sure your system supports GUI applications
- On macOS, check System Preferences → Security & Privacy → Accessibility

## What to Expect

When you run the application, you should see:
1. A window titled "TaskTorch - Dashboard" (900×700px)
2. Navigation buttons at the top (Dashboard, Calendar View, Add Task, Settings)
3. A list of upcoming tasks (if any exist)
4. You can click buttons to navigate between views

## First Time Setup

The application will automatically create a `data/` folder with:
- `tasks.csv` - Your tasks (empty initially)
- `classes.csv` - Your courses (empty initially)  
- `settings.txt` - Your settings (defaults)

You can start adding tasks right away!

