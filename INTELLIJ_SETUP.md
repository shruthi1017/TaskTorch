# IntelliJ IDEA Setup Guide for TaskTorch

## Step-by-Step Instructions

### 1. Open the Project
1. Launch IntelliJ IDEA
2. **File → Open** (or ⌘O)
3. Navigate to: `/Users/shruthisenthilarasu/Downloads/Task Torch`
4. Click **Open**
5. Select **"Open as Project"** if prompted

### 2. Wait for Maven Sync
- IntelliJ should automatically detect the `pom.xml` file
- A notification will appear: **"Maven projects need to be imported"**
- Click **"Import Maven Project"** or **"Enable Auto-Import"**
- Wait for dependencies to download (JavaFX 17 will be downloaded automatically)
- You can see progress in the bottom-right corner

**If Maven doesn't auto-sync:**
- Go to **View → Tool Windows → Maven**
- Click the **refresh icon** (🔄) in the Maven tool window

### 3. Verify Project Structure
1. **File → Project Structure** (⌘;)
2. Under **Project**:
   - **SDK**: Should be Java 11 or higher (e.g., 11, 17, 21)
   - **Language level**: Should match your JDK version
3. Under **Modules**:
   - Make sure your module is selected
   - **Language level**: Should be 11 or higher
4. Click **OK**

### 4. Create Run Configuration

#### Option A: Quick Run (Recommended)
1. Navigate to: `src/main/java/com/tasktorch/TaskTorchApp.java`
2. Right-click on the file or on the class name
3. Select **"Run 'TaskTorchApp.main()'"**
4. The application should launch!

#### Option B: Manual Run Configuration (If Option A doesn't work)
1. **Run → Edit Configurations...**
2. Click **+** → **Application**
3. Configure:
   - **Name**: `TaskTorch`
   - **Main class**: `com.tasktorch.TaskTorchApp`
   - **Use classpath of module**: Select your module
   - **VM options**: Leave empty (Maven handles JavaFX dependencies)
4. Click **OK**
5. Click **Run** (▶️) or press **⌃R**

### 5. Alternative: Use Maven Run Configuration
1. **Run → Edit Configurations...**
2. Click **+** → **Maven**
3. Configure:
   - **Name**: `TaskTorch (Maven)`
   - **Working directory**: `/Users/shruthisenthilarasu/Downloads/Task Torch`
   - **Command line**: `javafx:run`
4. Click **OK**
5. Run it!

## Troubleshooting

### Issue: "JavaFX runtime components are missing"
**Solution**: The Maven dependencies should handle this. Try:
1. **File → Invalidate Caches / Restart...**
2. Select **"Invalidate and Restart"**
3. After restart, let Maven sync again

### Issue: "Cannot resolve symbol 'javafx'"
**Solution**:
1. **View → Tool Windows → Maven**
2. Click **Reload All Maven Projects** (🔄)
3. Wait for dependencies to download

### Issue: Application doesn't start / No window appears
**Solution**:
1. Check the **Run** tool window at the bottom for error messages
2. Make sure you're using Java 11 or higher:
   - **File → Project Structure → Project → SDK**
3. Try running via Maven instead:
   - **Run → Edit Configurations → + → Maven**
   - Command: `javafx:run`

### Issue: Maven not found
**Solution**:
1. **File → Settings → Build, Execution, Deployment → Build Tools → Maven**
2. Set **Maven home directory** to your Maven installation
3. Or use IntelliJ's bundled Maven (usually works fine)

## Quick Test
After setup, you should be able to:
1. See the project structure in the Project tool window
2. See Maven dependencies in **External Libraries** (expand to see JavaFX)
3. Run the application and see a window titled "TaskTorch - Homework & Deadline Organizer"

## Requirements Checklist
- ✅ Java 11+ JDK installed
- ✅ IntelliJ IDEA (Community or Ultimate)
- ✅ Maven (bundled with IntelliJ or installed separately)
- ✅ Project opened in IntelliJ
- ✅ Maven dependencies synced
- ✅ Run configuration created

## Need Help?
If you encounter any issues:
1. Check the **Run** tool window for error messages
2. Check **View → Tool Windows → Maven** for dependency issues
3. Try running from terminal: `mvn javafx:run` to see if it's an IntelliJ-specific issue

