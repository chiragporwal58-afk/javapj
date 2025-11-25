# How to Run in VS Code

## 🚀 Quick Start - 3 Easy Methods

### Method 1: Using Run Button (Easiest!)

1. **Open the project** in VS Code (double-click `task-manager.code-workspace`)
2. **Open** `src/main/java/com/taskmanager/Main.java`
3. **Click the "Run" button** (▶️) that appears above the `main` method
   - OR press `Ctrl+F5` (Run without debugging)
   - OR press `F5` (Run with debugging)

### Method 2: Using Debug/Run Panel

1. **Press `Ctrl+Shift+D`** to open the Run and Debug panel
2. **Select** "Run Task Management System" from the dropdown
3. **Click the green play button** (▶️) or press `F5`

### Method 3: Using Command Palette

1. **Press `Ctrl+Shift+P`** to open Command Palette
2. **Type**: "Java: Run Java"
3. **Select** the option and choose `Main.java`

## 🎯 All Available Run Options

### Run Configurations

I've set up two configurations for you:

1. **"Run Task Management System"**
   - Runs the application normally
   - Use: `Ctrl+F5` or select from Run panel

2. **"Debug Task Management System"**
   - Runs with debugging enabled
   - You can set breakpoints and step through code
   - Use: `F5` or select from Run panel

## 🛠️ Build Tasks

You can also use VS Code tasks:

1. **Press `Ctrl+Shift+P`**
2. **Type**: "Tasks: Run Task"
3. **Choose from**:
   - **"Compile Java Project"** - Compiles all Java files
   - **"Compile and Run"** - Compiles and runs in one go
   - **"Run Application"** - Runs the compiled application
   - **"Clean Build"** - Cleans and prepares for fresh build

## 🐛 Debugging Features

### Set Breakpoints

1. **Click in the gutter** (left of line numbers) to set a breakpoint
2. **Press `F5`** to start debugging
3. The execution will pause at your breakpoint
4. **Use debug controls**:
   - `F10` - Step Over
   - `F11` - Step Into
   - `Shift+F11` - Step Out
   - `F5` - Continue
   - `Shift+F5` - Stop

### Debug Console

- View variables in the **Variables** panel
- Execute expressions in the **Debug Console**
- See call stack in the **Call Stack** panel

## ⌨️ Keyboard Shortcuts

| Action | Shortcut |
|--------|----------|
| Run | `Ctrl+F5` |
| Debug | `F5` |
| Stop | `Shift+F5` |
| Run Panel | `Ctrl+Shift+D` |
| Tasks | `Ctrl+Shift+P` → "Tasks: Run Task" |
| Terminal | `` Ctrl+` `` |

## 📋 Step-by-Step: First Time Setup

1. **Open VS Code**
   - Double-click `task-manager.code-workspace`
   - OR File → Open Folder → Select `javapj` folder

2. **Install Java Extensions** (if prompted)
   - VS Code will suggest installing "Extension Pack for Java"
   - Click "Install" if prompted

3. **Wait for Java Language Server**
   - Bottom right corner will show "Java Projects" loading
   - Wait until it says "Java Projects" (not loading)

4. **Open Main.java**
   - Navigate to `src/main/java/com/taskmanager/Main.java`
   - Click on the file

5. **Run the Application**
   - Click the **▶️ Run** button above `main` method
   - OR press `Ctrl+F5`

## ✅ Verify Everything Works

After running, you should see in the **Terminal** (bottom panel):

```
=== Task Management System ===
Demonstrating: OOP, Collections, Stream API, NIO2, JDBC, Multithreading

System initialized successfully!

=== Main Menu ===
1. Create Task
...
```

## 🔧 Troubleshooting

### "Main class not found"
- **Solution**: Make sure you've compiled first
  - Run task: "Compile Java Project"
  - OR run: `.\compile.bat` in terminal

### "ClassNotFoundException: org.h2.Driver"
- **Solution**: Make sure `lib/h2-2.2.224.jar` exists
- If missing, run: `.\download-h2.ps1`

### "Java extension not working"
- **Solution**: 
  1. Press `Ctrl+Shift+X` to open Extensions
  2. Search for "Extension Pack for Java"
  3. Install it
  4. Reload VS Code

### "Cannot resolve symbol"
- **Solution**: 
  1. Press `Ctrl+Shift+P`
  2. Type: "Java: Clean Java Language Server Workspace"
  3. Select and restart

## 🎓 Pro Tips

1. **Use Integrated Terminal**
   - Press `` Ctrl+` `` to open terminal
   - Run commands directly: `.\compile.bat`, `.\run.bat`

2. **Multiple Terminals**
   - Click the `+` icon in terminal to open new terminal
   - Useful for running multiple things at once

3. **Watch Variables**
   - While debugging, add variables to "Watch" panel
   - See values update in real-time

4. **Quick Fix**
   - Hover over errors to see suggestions
   - Press `Ctrl+.` for quick fixes

## 📁 Configuration Files Created

- `.vscode/launch.json` - Run and debug configurations
- `.vscode/tasks.json` - Build and run tasks
- `.vscode/settings.json` - Java project settings

## 🚀 Ready to Code!

Everything is configured! Just:
1. Open `Main.java`
2. Press `Ctrl+F5` or click the Run button
3. Start coding! 🎉

---

**Happy Coding in VS Code!** 🚀

