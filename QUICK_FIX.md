# Quick Fix for Java Version Error

## The Problem
VS Code is using Java 21 (from extension) but your code was compiled with Java 24.

## ✅ EASIEST FIX - Use VS Code Terminal

**Instead of using the Run button, use the terminal:**

1. **Open terminal in VS Code**: Press `` Ctrl+` ``
2. **Run this command**:
   ```powershell
   java -cp "target/classes;lib/h2-2.2.224.jar" com.taskmanager.Main
   ```

This uses your **system Java 24** which matches your compiled classes!

## ✅ Alternative: Use the Task

1. **Press `Ctrl+Shift+P`**
2. **Type**: "Tasks: Run Task"
3. **Select**: "Run with System Java"

## ✅ Or Use the Batch File

**Double-click**: `run-with-system-java.bat`

This will run using your system Java 24.

## 🔧 Permanent Fix: Configure VS Code Java Extension

1. **Press `Ctrl+Shift+P`**
2. **Type**: "Java: Configure Java Runtime"
3. **Click**: "Download JDK" or "Configure Runtime"
4. **Select**: Java 24 (or let it auto-detect)
5. **Set as default**

Then reload VS Code:
- **Press `Ctrl+Shift+P`**
- **Type**: "Developer: Reload Window"

## 🎯 Right Now - Just Use Terminal!

The **fastest solution** is to use VS Code's integrated terminal:

1. Press `` Ctrl+` `` (backtick key)
2. Type: `java -cp "target/classes;lib/h2-2.2.224.jar" com.taskmanager.Main`
3. Press Enter

**Done!** Your app will run! 🚀

