# How to Push to GitHub

## Step-by-Step Guide

### Step 1: Initialize Git (If Not Already Done)

Open terminal in VS Code (`` Ctrl+` ``) and run:

```powershell
git init
```

### Step 2: Add All Files

```powershell
git add .
```

### Step 3: Create Initial Commit

```powershell
git commit -m "Initial commit: Task Management System with OOP, Collections, Stream API, NIO2, JDBC, and Multithreading"
```

### Step 4: Create GitHub Repository

1. **Go to GitHub.com** and sign in
2. **Click the "+" icon** (top right) → **"New repository"**
3. **Repository name**: `task-management-system` (or any name you like)
4. **Description**: "A comprehensive Task Management System demonstrating Java OOP, Collections, Stream API, NIO2, JDBC, and Multithreading"
5. **Visibility**: Choose Public or Private
6. **DO NOT** initialize with README, .gitignore, or license (we already have these)
7. **Click "Create repository"**

### Step 5: Connect Local Repository to GitHub

After creating the repository, GitHub will show you commands. Use these:

```powershell
# Add remote (replace YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/task-management-system.git

# Rename branch to main (if needed)
git branch -M main

# Push to GitHub
git push -u origin main
```

### Step 6: Enter Credentials

- **Username**: Your GitHub username
- **Password**: Use a **Personal Access Token** (not your password)
  - Go to GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
  - Generate new token with `repo` permissions
  - Use this token as password

## Quick Commands (Copy & Paste)

```powershell
# Initialize (if needed)
git init

# Add all files
git add .

# Commit
git commit -m "Initial commit: Task Management System"

# Add remote (REPLACE YOUR_USERNAME and REPO_NAME)
git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git

# Push
git branch -M main
git push -u origin main
```

## Alternative: Using GitHub CLI (If Installed)

If you have GitHub CLI installed:

```powershell
gh repo create task-management-system --public --source=. --remote=origin --push
```

## What Gets Pushed

✅ All source code files  
✅ Documentation (README.md, statement.md, etc.)  
✅ Configuration files (pom.xml, .vscode/, etc.)  
❌ Compiled classes (target/) - excluded by .gitignore  
❌ H2 JAR file (lib/) - you may want to exclude this too  

## Update .gitignore (Optional)

If you want to exclude the H2 JAR (since it can be downloaded), add to `.gitignore`:

```
lib/*.jar
```

But keep the `lib/` directory structure.

## Future Updates

After making changes:

```powershell
git add .
git commit -m "Description of changes"
git push
```

## Troubleshooting

### "remote origin already exists"
```powershell
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git
```

### "failed to push some refs"
```powershell
git pull origin main --allow-unrelated-histories
git push -u origin main
```

### "authentication failed"
- Use Personal Access Token instead of password
- Or set up SSH keys

## Repository Structure on GitHub

Your GitHub repo will show:
- 📁 src/ - All Java source files
- 📄 README.md - Project documentation
- 📄 statement.md - Project statement
- 📄 pom.xml - Maven configuration
- 📁 .vscode/ - VS Code settings
- 📄 .gitignore - Git ignore rules

## 🎉 Done!

Once pushed, your repository will be live on GitHub and you can:
- Share the link
- Clone it on other machines
- Collaborate with others
- Show it in your portfolio

