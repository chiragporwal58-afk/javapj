# 🔑 How to Get Personal Access Token from GitHub

## 📍 Step-by-Step Guide

### Step 1: Go to GitHub Settings

1. **Open browser** and go to: **https://github.com**
2. **Sign in** as `chiragporwal58-afk`
3. **Click your profile picture** (top right corner)
4. **Click "Settings"** (from the dropdown menu)

### Step 2: Navigate to Developer Settings

1. In the left sidebar, scroll down
2. Look for **"Developer settings"** (at the bottom of the left menu)
3. **Click "Developer settings"**

### Step 3: Go to Personal Access Tokens

1. In the left sidebar, you'll see:
   - **Personal access tokens**
   - **OAuth Apps**
   - **GitHub Apps**
   
2. **Click "Personal access tokens"**

3. You'll see two options:
   - **Tokens (classic)** ← Click this one!
   - **Fine-grained tokens**

### Step 4: Generate New Token

1. **Click "Generate new token"** button
2. **Select "Generate new token (classic)"** from the dropdown

### Step 5: Configure Token

1. **Note** (name): `javapj Project` (or any name you like)
2. **Expiration**: 
   - Choose "90 days" (recommended)
   - OR "No expiration" (if you want it to never expire)
3. **Select scopes**: 
   - Scroll down and find **"repo"**
   - ✅ **Check the box** next to "repo"
   - This gives full control of private repositories
4. **Scroll to bottom** and click **"Generate token"** (green button)

### Step 6: Copy the Token

1. **IMPORTANT**: You'll see the token only ONCE!
2. **Copy it immediately** - it looks like: `ghp_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx`
3. **Save it somewhere safe** (notepad, password manager, etc.)
4. You won't be able to see it again!

## 🎯 Direct Links

### Quick Access:
- **Settings**: https://github.com/settings
- **Developer Settings**: https://github.com/settings/apps
- **Personal Access Tokens**: https://github.com/settings/tokens
- **Generate New Token**: https://github.com/settings/tokens/new

## 📋 Visual Path

```
GitHub.com
  ↓
Your Profile Picture (top right)
  ↓
Settings
  ↓
Left Sidebar → Scroll Down
  ↓
Developer settings
  ↓
Personal access tokens
  ↓
Tokens (classic)
  ↓
Generate new token (classic)
  ↓
Fill form → Generate token
  ↓
Copy token!
```

## ✅ What the Token Looks Like

The token will look like this:
```
ghp_1234567890abcdefghijklmnopqrstuvwxyz123456
```

It starts with `ghp_` followed by a long string of letters and numbers.

## 🔐 Using the Token

When you push to GitHub and it asks for password:
- **Username**: `chiragporwal58-afk`
- **Password**: Paste your **Personal Access Token** (the `ghp_...` string)

## ⚠️ Important Notes

1. **Token is like a password** - keep it secret!
2. **You can only see it once** - copy it immediately
3. **If you lose it** - generate a new one
4. **Token expires** - unless you set "No expiration"
5. **You can revoke tokens** - go back to settings and delete them

## 🚨 If You Can't Find It

### Alternative Method:
1. Go directly to: **https://github.com/settings/tokens**
2. If you're not signed in, sign in first
3. Then follow Step 4-6 above

## 📱 Mobile Users

If you're on mobile:
1. Open GitHub in browser (not app)
2. Go to: https://github.com/settings/tokens
3. Follow the same steps

## ✅ Quick Checklist

- [ ] Signed in as `chiragporwal58-afk`
- [ ] Went to Settings → Developer settings
- [ ] Clicked "Personal access tokens" → "Tokens (classic)"
- [ ] Clicked "Generate new token (classic)"
- [ ] Named it "javapj Project"
- [ ] Selected "repo" scope
- [ ] Generated token
- [ ] Copied token immediately
- [ ] Saved token somewhere safe

## 🎉 Done!

Now you have your Personal Access Token! Use it as your password when pushing to GitHub.

