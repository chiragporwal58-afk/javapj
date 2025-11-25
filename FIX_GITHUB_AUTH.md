# Fix GitHub Authentication Error

## Problem
```
error: remote origin already exists.
remote: Permission to chiragporwal58-afk/javaproject.git denied to bunny123-stack.
fatal: unable to access 'https://github.com/chiragporwal58-afk/javaproject.git/': The requested URL returned error: 403
```

## What This Means
- You're logged in as: **bunny123-stack**
- Trying to push to: **chiragporwal58-afk/javaproject.git**
- You don't have permission to push to that repository

## Solutions

### Solution 1: Create Your Own Repository (Recommended)

1. **Go to GitHub.com** and sign in as **bunny123-stack**
2. **Create a new repository**:
   - Click "+" → "New repository"
   - Name: `task-management-system` (or any name)
   - Make it Public or Private
   - **DO NOT** initialize with README
   - Click "Create repository"

3. **Update the remote URL**:
   ```powershell
   git remote remove origin
   git remote add origin https://github.com/bunny123-stack/task-management-system.git
   git push -u origin main
   ```

### Solution 2: Use chiragporwal58-afk Account

If you want to use the `chiragporwal58-afk` account:

1. **Sign out** of GitHub in your browser
2. **Sign in** as `chiragporwal58-afk`
3. **Clear saved credentials**:
   ```powershell
   # Windows Credential Manager
   # Search for "Credential Manager" in Windows
   # Remove GitHub credentials
   ```
4. **Try pushing again** - it will ask for credentials
5. **Use Personal Access Token** for `chiragporwal58-afk` account

### Solution 3: Update Remote to Your Account

If you want to push to your own account:

```powershell
# Remove existing remote
git remote remove origin

# Add your repository (replace YOUR_USERNAME and REPO_NAME)
git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git

# Push
git push -u origin main
```

## Quick Fix Script

I've created `fix-github-remote.bat` - run it and enter your repository URL!

## Create Personal Access Token

If you need to authenticate:

1. **GitHub** → **Settings** → **Developer settings**
2. **Personal access tokens** → **Tokens (classic)**
3. **Generate new token (classic)**
4. **Name**: "Task Management System"
5. **Select scopes**: Check `repo` (full control)
6. **Generate token**
7. **Copy the token** (save it somewhere safe!)
8. **Use this token as password** when pushing

## Step-by-Step: Create Your Own Repo

1. **Go to**: https://github.com/new
2. **Repository name**: `task-management-system`
3. **Description**: "Task Management System - Java OOP, Collections, Stream API, NIO2, JDBC, Multithreading"
4. **Visibility**: Public or Private
5. **DO NOT** check "Initialize with README"
6. **Click**: "Create repository"

Then run:
```powershell
git remote remove origin
git remote add origin https://github.com/bunny123-stack/task-management-system.git
git push -u origin main
```

When asked for password, use your **Personal Access Token**!

