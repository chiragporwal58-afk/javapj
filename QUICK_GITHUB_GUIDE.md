# 🚀 Quick Guide: Push to GitHub

## ✅ Fastest Way (3 Steps)

### Step 1: Prepare and Commit
**Double-click**: `push-to-github.bat`

This will:
- Add all files
- Create initial commit

### Step 2: Create GitHub Repository

1. Go to **https://github.com** and sign in
2. Click **"+"** (top right) → **"New repository"**
3. **Name**: `task-management-system` (or any name)
4. **Description**: "Task Management System - Java OOP, Collections, Stream API, NIO2, JDBC, Multithreading"
5. **Visibility**: Public or Private
6. **DO NOT** check "Initialize with README" (we already have files)
7. Click **"Create repository"**

### Step 3: Connect and Push

**Option A: Use the script**
1. **Double-click**: `setup-github-remote.bat`
2. **Enter** your GitHub repository URL (from Step 2)
3. **Double-click**: `push-now.bat`

**Option B: Manual commands**
```powershell
# Replace YOUR_USERNAME and REPO_NAME
git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git
git branch -M main
git push -u origin main
```

## 📋 Complete Command List

If you prefer to do it manually:

```powershell
# 1. Initialize (if needed)
git init

# 2. Add all files
git add .

# 3. Commit
git commit -m "Initial commit: Task Management System"

# 4. Add remote (REPLACE with your GitHub URL)
git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git

# 5. Set branch name
git branch -M main

# 6. Push
git push -u origin main
```

## 🔐 Authentication

When pushing, GitHub will ask for:
- **Username**: Your GitHub username
- **Password**: Use a **Personal Access Token** (NOT your password)

### Create Personal Access Token:

1. GitHub → **Settings** → **Developer settings**
2. **Personal access tokens** → **Tokens (classic)**
3. **Generate new token (classic)**
4. **Select scopes**: Check `repo` (full control)
5. **Generate token**
6. **Copy the token** (you won't see it again!)
7. Use this token as your password when pushing

## 📁 What Gets Pushed

✅ All Java source files  
✅ Documentation (README.md, statement.md, etc.)  
✅ Configuration files (pom.xml, .vscode/, etc.)  
✅ Helper scripts  
❌ Compiled classes (target/) - excluded  
❌ H2 JAR file (lib/*.jar) - excluded (can be downloaded)  
❌ Data files (data/) - excluded  

## 🎯 After Pushing

Your repository will be live at:
```
https://github.com/YOUR_USERNAME/REPO_NAME
```

You can:
- Share the link
- Clone on other machines
- Show in your portfolio
- Collaborate with others

## 🔄 Future Updates

After making changes:

```powershell
git add .
git commit -m "Description of your changes"
git push
```

## ❓ Troubleshooting

### "remote origin already exists"
```powershell
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git
```

### "authentication failed"
- Use Personal Access Token, not password
- Make sure token has `repo` permissions

### "repository not found"
- Make sure repository exists on GitHub
- Check the URL is correct
- Verify you have access to the repository

### "failed to push some refs"
```powershell
git pull origin main --allow-unrelated-histories
git push -u origin main
```

## 📝 Git Configuration (First Time)

If you haven't configured git:

```powershell
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

## 🎉 Done!

Once pushed, your code is on GitHub! 🚀

