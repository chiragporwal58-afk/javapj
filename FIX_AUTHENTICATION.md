# 🔐 Fix Authentication Error

## Problem
You're logged in as `bunny123-stack` but trying to push to `chiragporwal58-afk/javapj.git`

## ✅ Solution: Clear Credentials and Re-authenticate

### Option 1: Clear Windows Credentials (Recommended)

1. **Open Windows Credential Manager**:
   - Press `Windows Key + R`
   - Type: `control /name Microsoft.CredentialManager`
   - Press Enter

2. **Go to**: "Windows Credentials"

3. **Find and remove**:
   - `git:https://github.com`
   - Any GitHub-related credentials

4. **Try pushing again** - it will ask for new credentials

### Option 2: Use Git Credential Manager

Run these commands:

```powershell
# Clear cached credentials
git credential-manager erase https://github.com

# Or for Windows
git credential reject https://github.com
```

### Option 3: Update Remote to Use SSH (Alternative)

If you have SSH keys set up:

```powershell
git remote remove origin
git remote add origin git@github.com:chiragporwal58-afk/javapj.git
git push -u origin main
```

### Option 4: Use Personal Access Token in URL (Quick Fix)

```powershell
# Remove old remote
git remote remove origin

# Add remote with token (replace YOUR_TOKEN with your Personal Access Token)
git remote add origin https://YOUR_TOKEN@github.com/chiragporwal58-afk/javapj.git

# Push
git push -u origin main
```

## 🔑 Create Personal Access Token for chiragporwal58-afk

1. **Sign in to GitHub** as `chiragporwal58-afk`
2. Go to: **https://github.com/settings/tokens**
3. Click: **"Generate new token (classic)"**
4. **Token name**: "javapj Project"
5. **Expiration**: Choose (90 days recommended)
6. **Select scopes**: ✅ Check **`repo`** (full control)
7. Click: **"Generate token"**
8. **Copy the token** (save it!)

## 🚀 After Clearing Credentials

When you push again, it will ask for:
- **Username**: `chiragporwal58-afk`
- **Password**: Paste your **Personal Access Token**

## 📋 Quick Fix Commands

```powershell
# Method 1: Clear credentials and push
git credential-manager erase https://github.com
git push -u origin main

# Method 2: Use credential helper
git config --global credential.helper manager-core
git push -u origin main
```

## ✅ Recommended Steps

1. **Clear Windows Credentials** (see Option 1 above)
2. **Create Personal Access Token** for `chiragporwal58-afk`
3. **Try pushing again**: `git push -u origin main`
4. **Enter credentials**:
   - Username: `chiragporwal58-afk`
   - Password: Your Personal Access Token

## 🎯 Alternative: Use bunny123-stack Account

If you want to use `bunny123-stack` account instead:

```powershell
# Update remote to your account
git remote remove origin
git remote add origin https://github.com/bunny123-stack/javapj.git

# Create repository on GitHub as bunny123-stack
# Then push
git push -u origin main
```

## 🔍 Check Current Authentication

To see what account Git is using:

```powershell
git config --global user.name
git config --global user.email
```

These should match your GitHub account.

