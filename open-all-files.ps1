# PowerShell script to open all files in VS Code
Write-Host "Opening all project files in VS Code..." -ForegroundColor Green

$files = @(
    "src\main\java\com\taskmanager\Main.java",
    "src\main\java\com\taskmanager\model\Task.java",
    "src\main\java\com\taskmanager\model\TaskPriority.java",
    "src\main\java\com\taskmanager\model\TaskStatus.java",
    "src\main\java\com\taskmanager\dao\TaskDAO.java",
    "src\main\java\com\taskmanager\dao\FileTaskDAO.java",
    "src\main\java\com\taskmanager\dao\DatabaseTaskDAO.java",
    "src\main\java\com\taskmanager\service\TaskService.java",
    "src\main\java\com\taskmanager\util\DatabaseUtil.java",
    "src\main\java\com\taskmanager\util\FileUtil.java",
    "src\main\java\com\taskmanager\thread\TaskProcessor.java",
    "src\main\java\com\taskmanager\thread\TaskScheduler.java",
    "src\main\java\com\taskmanager\exception\TaskException.java",
    "src\main\java\com\taskmanager\exception\DatabaseException.java",
    "pom.xml",
    "README.md",
    "statement.md",
    "CODE_STRUCTURE.md"
)

foreach ($file in $files) {
    if (Test-Path $file) {
        code $file
    } else {
        Write-Host "File not found: $file" -ForegroundColor Yellow
    }
}

Write-Host "All files opened!" -ForegroundColor Green

