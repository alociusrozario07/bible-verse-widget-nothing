# Bible Verse Widget for Nothing Phones

A minimalist Android widget designed for Nothing phones that displays inspirational Bible verses with hourly automatic updates.

## Features

✨ **Nothing OS Design Aesthetic**
- Signature red glow effect (#FF0000)
- Monospace fonts and clean typography
- Black background with red accents
- Minimalist interface

⏰ **Hourly Updates**
- Automatically changes verse every hour
- 24 carefully selected Bible verses
- Shows current time in widget

📱 **Widget Specifications**
- Minimum size: 4x3 grid cells
- Resizable (horizontal and vertical)
- Low battery consumption
- No internet required

## Installation Instructions

### For End Users:

1. **Download the APK** (once built)
2. **Install on your Nothing phone**
   - Enable "Install from unknown sources" in Settings
   - Tap the APK file to install
3. **Add Widget to Home Screen**
   - Long press on home screen
   - Tap "Widgets"
   - Find "Bible Verse Widget"
   - Drag to desired location

### For Developers:

#### Prerequisites
- Android Studio (latest version)
- Android SDK 26 or higher
- Nothing Phone (or any Android device) for testing

#### Build Steps

1. **Clone or download this project**

2. **Open in Android Studio**
   ```
   File → Open → Select BibleVerseWidget folder
   ```

3. **Sync Gradle**
   - Android Studio will automatically sync
   - Wait for dependencies to download

4. **Build the APK**
   ```
   Build → Build Bundle(s) / APK(s) → Build APK(s)
   ```

5. **Install on device**
   - Connect Nothing phone via USB
   - Enable USB debugging in Developer Options
   - Click Run (green play button) or use:
   ```
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## Widget Customization

### Adding More Verses

Edit `BibleVerseWidget.java` and add to the arrays:

```java
private static final String[] VERSES = {
    // Add your verse text here
};

private static final String[] REFERENCES = {
    // Add corresponding reference here
};
```

### Changing Update Frequency

In `BibleVerseWidget.java`, modify the schedule:

```java
// For 30-minute updates:
alarmManager.setRepeating(
    AlarmManager.RTC,
    calendar.getTimeInMillis(),
    AlarmManager.INTERVAL_HALF_HOUR,  // Changed from INTERVAL_HOUR
    pendingIntent
);
```

### Customizing Colors

Edit `widget_layout.xml` and `widget_background.xml`:

- Time color: `android:textColor="#FF0000"`
- Border color: `android:color="#FF0000"`
- Background: `android:color="#000000"`

## Technical Details

**Languages:** Java, XML  
**Min SDK:** 26 (Android 8.0)  
**Target SDK:** 34 (Android 14)  
**Permissions:** RECEIVE_BOOT_COMPLETED (for hourly alarms)

## File Structure

```
BibleVerseWidget/
├── app/
│   ├── src/main/
│   │   ├── java/com/nothingwidget/bibleverse/
│   │   │   ├── BibleVerseWidget.java
│   │   │   └── VerseUpdateReceiver.java
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   └── widget_layout.xml
│   │   │   ├── drawable/
│   │   │   │   └── widget_background.xml
│   │   │   ├── xml/
│   │   │   │   └── bible_verse_widget_info.xml
│   │   │   └── values/
│   │   │       ├── strings.xml
│   │   │       └── styles.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

## Verses Included

The widget includes 24 verses rotating throughout the day:
- John 3:16
- Philippians 4:13
- Psalm 23:1
- Proverbs 3:5
- And 20 more inspiring verses...

## Troubleshooting

**Widget not updating?**
- Check battery optimization settings
- Ensure the app isn't being killed in background

**Widget shows old time?**
- Refresh by removing and re-adding widget
- Check system time settings

**Build errors?**
- Ensure Android SDK 26+ is installed
- Sync Gradle files
- Clean and rebuild project

## License

Free to use and modify for personal use. If distributing, please credit the original creator.

## Contributing

Feel free to submit pull requests with:
- Additional Bible verses
- UI improvements
- Bug fixes
- Feature enhancements

---

**Designed for Nothing Phone** 🔴⚫
