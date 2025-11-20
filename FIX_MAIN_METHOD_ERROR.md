# Fix: "Cannot find a class with the main method"

The main method exists in `TaskTorchApp.java`. This error is usually an IDE configuration issue. Here's how to fix it:

## Solution 1: Refresh Maven Project (IntelliJ IDEA)

1. **Open the Maven tool window**:
   - View → Tool Windows → Maven
   - Or click the Maven icon on the right sidebar

2. **Reload Maven project**:
   - Click the refresh/reload icon (🔄) in the Maven tool window
   - Or: Right-click on `pom.xml` → Maven → Reload project

3. **Mark source directories**:
   - Right-click on `src/main/java` folder → Mark Directory as → Sources Root
   - Right-click on `src/main/resources` folder → Mark Directory as → Resources Root

4. **Invalidate caches**:
   - File → Invalidate Caches / Restart...
   - Select "Invalidate and Restart"

## Solution 2: Set Up Run Configuration Manually

1. **Go to Run Configuration**:
   - Run → Edit Configurations...

2. **Add new configuration**:
   - Click **+** → Application

3. **Configure**:
   - **Name**: `TaskTorch`
   - **Main class**: `com.tasktorch.TaskTorchApp`
   - **Module**: Select your project module
   - **Working directory**: Select project root folder

4. **Apply and Run**

## Solution 3: Compile First

The project needs to be compiled. Try:

1. **Build the project**:
   - Build → Rebuild Project
   - Or press: `Cmd + Shift + F9` (Mac) / `Ctrl + Shift + F9` (Windows)

2. **Then run**:
   - Right-click `TaskTorchApp.java` → Run 'TaskTorchApp.main()'

## Solution 4: Check Project Structure

1. **Open Project Structure**:
   - File → Project Structure (⌘; on Mac / Ctrl+Alt+Shift+S on Windows)

2. **Check SDK**:
   - Project → Project SDK: Should be Java 11 or higher
   - Project → Project language level: Should match SDK (11+)

3. **Check Modules**:
   - Modules → Your module → Sources tab
   - Make sure `src/main/java` is marked as "Sources"
   - Make sure `src/main/resources` is marked as "Resources"

## Solution 5: Use Maven to Run

If IDE isn't working, use Maven directly:

1. **Open Terminal** in IntelliJ (View → Tool Windows → Terminal)

2. **Run**:
   ```bash
   mvn clean compile
   mvn javafx:run
   ```

## Quick Fix Checklist

- [ ] Maven project reloaded
- [ ] `src/main/java` marked as Sources Root
- [ ] `src/main/resources` marked as Resources Root
- [ ] Java SDK 11+ selected
- [ ] Project compiled (Build → Rebuild Project)
- [ ] Run configuration set up with main class: `com.tasktorch.TaskTorchApp`

## Verify Main Method Location

The main method is in:
- **File**: `src/main/java/com/tasktorch/TaskTorchApp.java`
- **Method**: `public static void main(String[] args)`
- **Line**: 24

If you still see the error after trying these solutions, make sure:
1. The file exists at the correct path
2. The file isn't corrupted
3. JavaFX dependencies are downloaded (check Maven tool window)

