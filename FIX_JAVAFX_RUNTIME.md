# Fix: "JavaFX runtime components are missing"

This error occurs because JavaFX is not included with Java 11+. Here are the solutions:

## Solution 1: Add VM Options to Run Configuration (Recommended)

### In IntelliJ IDEA:

1. **Go to Run → Edit Configurations...**

2. **Select or create your "TaskTorch" configuration**

3. **Under "Modify options" → "Add VM options"**

4. **Add these VM options**:
   ```
   --module-path ${JAVAFX_HOME}/lib --add-modules javafx.controls,javafx.fxml
   ```
   **BUT** - if you don't have JAVAFX_HOME set, use this instead:
   ```
   --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml
   ```

   **OR** - Even better, let Maven handle it automatically:
   ```
   --module-path /Users/shruthisenthilarasu/.m2/repository/org/openjfx/javafx-controls/17/javafx-controls-17-mac.jar:/Users/shruthisenthilarasu/.m2/repository/org/openjfx/javafx-fxml/17/javafx-fxml-17-mac.jar --add-modules javafx.controls,javafx.fxml
   ```

5. **Click OK and Run**

## Solution 2: Use Maven to Run (Easiest!)

Instead of running as Java Application, use Maven:

1. **Open Terminal in IntelliJ** (View → Tool Windows → Terminal)

2. **Run**:
   ```bash
   mvn clean javafx:run
   ```

This automatically handles JavaFX dependencies!

## Solution 3: Download JavaFX SDK (Alternative)

1. **Download JavaFX SDK 17** from: https://openjfx.io/
   - Select macOS (or your OS)
   - Download the SDK

2. **Extract it** to a location like: `/Users/shruthisenthilarasu/javafx-sdk-17`

3. **In Run Configuration**, add VM options:
   ```
   --module-path /Users/shruthisenthilarasu/javafx-sdk-17/lib --add-modules javafx.controls,javafx.fxml
   ```

## Solution 4: Use IntelliJ's Built-in JavaFX Support

1. **Install JavaFX plugin** in IntelliJ:
   - File → Settings → Plugins
   - Search for "JavaFX" 
   - Install if available

2. **Or use Maven wrapper**:
   ```bash
   ./mvnw clean javafx:run
   ```

## ✅ Recommended: Use Maven Command

**Easiest solution** - Just run this in Terminal:
```bash
cd "/Users/shruthisenthilarasu/Downloads/Task Torch"
mvn clean javafx:run
```

The Maven JavaFX plugin automatically handles all the module path configuration for you!

---

## Quick Fix Summary:

1. **Terminal method** (easiest):
   ```bash
   mvn clean javafx:run
   ```

2. **Or in Run Configuration**:
   - Add VM options: `--module-path [javafx-lib-path] --add-modules javafx.controls,javafx.fxml`
   - But this requires knowing where JavaFX is installed

**Use the Terminal/Maven method** - it's the simplest! ✅

