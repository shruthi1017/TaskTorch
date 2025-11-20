# Fix: "Error: there is no registered task type 'Java'"

This error occurs because VS Code needs the Java extension pack installed to work with Java projects.

## Solution: Install Java Extensions

### Step 1: Install Required Extensions

1. Open VS Code
2. Go to **Extensions** (⌘⇧X on Mac / Ctrl+Shift+X on Windows)
3. Search for and install:
   - **Extension Pack for Java** (by Microsoft) - This includes:
     - Language Support for Java by Red Hat
     - Debugger for Java
     - Test Runner for Java
     - Maven for Java
     - Project Manager for Java
     - Visual Studio IntelliCode

### Step 2: Reload VS Code

After installing, reload VS Code (or restart it).

### Step 3: Open the Project

1. File → Open Folder
2. Select: `/Users/shruthisenthilarasu/Downloads/Task Torch`
3. Wait for Java extension to load and index the project

### Step 4: Run the Application

**Option A: Using Launch Configuration**
1. Go to Run and Debug (⇧⌘D / Ctrl+Shift+D)
2. Select "Run TaskTorch" from the dropdown
3. Click the green play button

**Option B: Using Tasks**
1. Terminal → Run Task (⇧⌘P → "Run Task")
2. Select "Java: Run TaskTorch"

**Option C: Using Maven**
1. Open Terminal (⌃` / Ctrl+`)
2. Run:
   ```bash
   mvn clean javafx:run
   ```

## Alternative: Use IntelliJ IDEA (Recommended)

VS Code can work with Java, but **IntelliJ IDEA** is better for Java/JavaFX projects:

1. **Open IntelliJ IDEA**
2. **File → Open**
3. Select the `Task Torch` folder
4. Wait for Maven to sync
5. Right-click `TaskTorchApp.java` → **Run 'TaskTorchApp.main()'**

## What I Created

I've added VS Code configuration files:
- `.vscode/tasks.json` - Maven build tasks
- `.vscode/launch.json` - Java launch configuration
- `.vscode/settings.json` - Java project settings

These will help VS Code work with your Java project once you install the Java extensions.

## Quick Fix Checklist

- [ ] Install "Extension Pack for Java" in VS Code
- [ ] Reload VS Code
- [ ] Open the project folder
- [ ] Wait for Java extension to index
- [ ] Try running from Run and Debug panel

After installing the Java extension pack, the error should disappear!

