# Fix Java Version Error in VS Code

## Problem
```
Error: UnsupportedClassVersionError: class file version 68.0
This version of the Java Runtime only recognizes class file versions up to 65.0
```

This happens because:
- Your system has **Java 24** (class file version 68.0)
- VS Code is using **Java 21** from the extension (supports up to version 65.0)

## Solution 1: Configure VS Code to Use System Java (Recommended)

### Step 1: Find Your Java Installation
Open PowerShell and run:
```powershell
java -version
where java
```

### Step 2: Update VS Code Settings

1. **Press `Ctrl+Shift+P`** in VS Code
2. **Type**: "Preferences: Open User Settings (JSON)"
3. **Add** this configuration (replace with your actual Java path):

```json
{
    "java.configuration.runtimes": [
        {
            "name": "JavaSE-24",
            "path": "C:\\Program Files\\Java\\jdk-24",
            "default": true
        }
    ],
    "java.jdt.ls.java.home": ""
}
```

### Step 3: Reload VS Code
- **Press `Ctrl+Shift+P`**
- **Type**: "Developer: Reload Window"
- **Press Enter**

## Solution 2: Recompile with Java 21 (Quick Fix)

If you want to use VS Code's Java 21, recompile:

1. **Open terminal in VS Code** (`` Ctrl+` ``)
2. **Run**:
```powershell
# Clean old compiled files
Remove-Item -Recurse -Force target\classes -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Path target\classes -Force | Out-Null

# Recompile (this will use system Java 24, which is fine)
javac -cp "lib/h2-2.2.224.jar" -d target/classes -sourcepath src/main/java src/main/java/com/taskmanager/**/*.java
```

Actually, the issue is VS Code is using Java 21 to RUN, not compile. Let's fix the launch configuration.

## Solution 3: Update Launch Configuration (Easiest!)

I've updated `.vscode/launch.json` to use the system Java. Just:

1. **Close VS Code completely**
2. **Reopen VS Code**
3. **Try running again** (`Ctrl+F5`)

## Solution 4: Set JAVA_HOME Environment Variable

1. **Open System Properties** → **Environment Variables**
2. **Add/Edit JAVA_HOME**:
   - Variable: `JAVA_HOME`
   - Value: `C:\Program Files\Java\jdk-24` (or your Java path)
3. **Add to Path**: `%JAVA_HOME%\bin`
4. **Restart VS Code**

## Quick Fix Right Now

Run this in VS Code terminal (`` Ctrl+` ``):

```powershell
# Clean and recompile
Remove-Item -Recurse -Force target\classes -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Path target\classes -Force | Out-Null
javac -cp "lib/h2-2.2.224.jar" -d target/classes -sourcepath src/main/java src/main/java/com/taskmanager/model/*.java src/main/java/com/taskmanager/exception/*.java src/main/java/com/taskmanager/util/*.java src/main/java/com/taskmanager/dao/*.java src/main/java/com/taskmanager/service/*.java src/main/java/com/taskmanager/thread/*.java src/main/java/com/taskmanager/Main.java
```

Then update `.vscode/launch.json` to use system Java instead of extension Java.

## Verify It Works

After applying the fix:
1. **Press `Ctrl+F5`** to run
2. You should see the application start without errors
3. The menu should appear in the terminal

## Still Having Issues?

1. **Check Java version VS Code is using**:
   - Press `Ctrl+Shift+P`
   - Type: "Java: Configure Java Runtime"
   - See which Java is selected

2. **Check system Java**:
   ```powershell
   java -version
   javac -version
   ```

3. **Make sure they match** or configure VS Code to use system Java

