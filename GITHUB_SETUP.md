# GitHub Setup Guide for Bible Verse Widget

## Quick Start - Upload to GitHub

### Step 1: Create New Repository
1. Go to https://github.com/new
2. Repository name: `bible-verse-widget-nothing`
3. Description: "Bible verse widget for Nothing phones with hourly updates"
4. Set to **Public** ✅ (required for free Codespaces)
5. **Do NOT** initialize with README, .gitignore, or license
6. Click **"Create repository"**

### Step 2: Upload Project Files
1. On your new empty repository page, click **"uploading an existing file"**
2. Download and extract the `BibleVerseWidget.zip` from Claude
3. Drag ALL folders into the GitHub upload area:
   - `app/` folder
   - `build.gradle`
   - `settings.gradle`
   - `gradlew`
   - `gradlew.bat`
   - `.gitignore`
   - `README.md`
   - `GITHUB_SETUP.md` (this file)
4. Commit message: "Initial commit - Bible Verse Widget"
5. Click **"Commit changes"**

### Step 3: Open GitHub Codespaces
1. Click the green **"Code"** button on your repository
2. Click the **"Codespaces"** tab
3. Click **"Create codespace on main"**
4. Wait 1-2 minutes for the environment to start
   - You'll see a VS Code interface in your browser
   - Terminal will appear at the bottom

### Step 4: Build the APK

In the Codespaces terminal (bottom of screen), run these commands:

```bash
# Make gradlew executable
chmod +x gradlew

# Build the unsigned release APK
./gradlew assembleRelease
```

Wait 2-5 minutes for the first build (downloads dependencies).

### Step 5: Find Your APK

Your APK will be located at:
```
app/build/outputs/apk/release/app-release-unsigned.apk
```

To download it:
1. Click the **Explorer** icon (top left)
2. Navigate to: `app` → `build` → `outputs` → `apk` → `release`
3. Right-click `app-release-unsigned.apk`
4. Select **"Download"**

### Step 6: Install on Nothing Phone

1. Transfer the APK to your Nothing Phone (1)
   - Email it to yourself, or
   - Use USB cable, or
   - Upload to Google Drive and download on phone
2. On your phone, tap the APK file
3. Allow installation from unknown sources if prompted
4. Install the app

### Step 7: Add Widget to Home Screen

1. Long-press on Nothing Phone home screen
2. Tap **"Widgets"**
3. Scroll to find **"Bible Verse Widget"**
4. Drag it to your desired location
5. Done! Verse will update every hour

---

## Troubleshooting

### "Permission denied" error
```bash
chmod +x gradlew
```

### Build fails with "SDK not found"
The Codespace should have Android SDK installed. If not:
```bash
sudo apt-get update
sudo apt-get install -y openjdk-17-jdk
```

### Can't find the APK
Make sure the build succeeded (no errors in terminal). Then check:
```bash
find . -name "*.apk"
```

### Want to customize verses?
Edit this file before building:
```
app/src/main/java/com/nothingwidget/bibleverse/BibleVerseWidget.java
```

---

## GitHub Codespaces Free Tier

- **60 hours/month** free
- **15 GB storage**
- More than enough for this project!

---

## Need Help?

If you run into issues:
1. Check that your repository is **Public**
2. Make sure you uploaded ALL files
3. Verify terminal commands match exactly
4. Check build errors in the terminal output

Happy building! 🚀
