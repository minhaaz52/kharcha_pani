# Quick Start Guide 🚀

## Get Your App Running in 5 Minutes

### ⚡ Ultra-Quick Start

```
1. Open Android Studio
2. File → Open → Select KharchaPani folder
3. Wait for Gradle Sync
4. Run → Run 'app'
5. Select device/emulator
6. See your ad app! 🎉
```

---

## Step-by-Step Setup

### Prerequisites Check ✓
- Android Studio installed? ✅
- Android SDK installed? ✅
- Emulator ready or physical device connected? ✅

### Step 1: Open Project

**In Android Studio:**
```
File → Open (or use Recent Projects)
Navigate to: D:\Programming\android_studio\KharchaPani
Click: Open
```

### Step 2: Gradle Sync

**Android Studio should prompt you automatically:**
```
File → Sync Now (if not prompted)
```

**Or use the notification bar at the top:**
- Click "Sync Now" when it appears

**Wait for completion** (usually 2-3 minutes on first sync)

### Step 3: Select Running Device

**Option A: Physical Device**
```
Plug in Android phone via USB
Enable USB debugging on phone
Android Studio auto-detects it
```

**Option B: Android Emulator**
```
Tools → Device Manager → Create Device
Or launch existing emulator
Wait for it to fully boot
```

### Step 4: Run the App

**Method 1: Green Play Button**
```
Click the green ▶ button in toolbar
Or press: Shift + F10
```

**Method 2: Menu**
```
Run → Run 'app'
```

**Wait for:**
- Gradle build (3-5 minutes first time)
- APK installation (1-2 minutes)
- App launch on device

---

## What You'll See

### On First Launch
```
┌──────────────────────────────────────┐
│        KharchaPani                   │
│   Split Bills, Save Money            │
│                                      │
│   ┌────────────────────────┐        │
│   │ Your Name              │        │
│   └────────────────────────┘        │
│                                      │
│      [ Register ]                    │
└──────────────────────────────────────┘
```

### Test the App

1. **Sign Up**
   - Type your name (e.g., "Alice")
   - Tap "Register"

2. **Create Bill**
   - You'll see green "+" button
   - Tap it
   - Enter: Title = "Test Bill", Amount = "5000"
   - Tap "Select Participants"

3. **Add Participants**
   - Create another user first:
     - Logout (tap user icon → logout)
     - Register "Bob"
   - Create bill again
   - Select Bob as participant
   - Tap "View Split"

4. **See Split**
   - Shows split breakdown
   - Each person owes ₹2500
   - Tap "Create Bill"

5. **View Bill**
   - Back to home screen
   - See your bill in the list
   - Shows amount, participants, date

---

## Common Issues & Solutions

### Issue: "JAVA_HOME not set"

**Fix:**
```
Windows:
1. Right-click "This PC" or "My Computer"
2. Click "Properties"
3. Click "Advanced system settings"
4. Click "Environment Variables"
5. Click "New" (under System variables)
6. Variable name: JAVA_HOME
7. Variable value: C:\Program Files\Android\Android Studio\jre
8. Click OK
9. Restart Android Studio
```

### Issue: Gradle Sync Fails

**Fix:**
```
1. File → Invalidate Caches
2. Select: "Invalidate and Restart"
3. Let Android Studio restart
4. Try File → Sync Now again
```

### Issue: App Crashes on Launch

**Fix:**
```
1. Run → Clean Project
2. Run → Build Project
3. Delete app from device: adb uninstall com.example.kharchapani
4. Run app again
5. Check Logcat for errors
```

### Issue: Device Not Detected

**Fix - Physical Device:**
```
1. Connect phone with USB cable
2. Enable USB Debugging:
   - Settings → Developer Options (enable first)
   - Enable "USB Debugging"
3. Trust the computer when prompted
4. In Android Studio: Run → Select Device
```

**Fix - Emulator:**
```
1. Tools → AVD Manager
2. Click play button on an AVD
3. Wait for emulator to fully load
4. Run app
```

### Issue: Build Takes Too Long

**This is normal!**
- First build: 5-10 minutes
- Subsequent builds: 2-3 minutes
- After Gradle cache warms up: <1 minute

**Speed up:**
Add to local.properties:
```
org.gradle.parallel=true
org.gradle.workers.max=4
android.enableBuildCache=true
```

---

## Keyboard Shortcuts

**Useful shortcuts while developing:**

```
Shift + F10        = Run app
Ctrl + Shift + B   = Build project
Ctrl + Alt + O     = Organize imports
Alt + Enter        = Quick fix
Ctrl + /           = Comment/uncomment
Ctrl + D           = Duplicate line
```

---

## Logcat Debugging

**View app logs:**

```
View → Tool Windows → Logcat
(or at bottom of Android Studio)

Search for:
- Filter: "kharchapani"
- Log level: "Verbose"

Watch in real-time as you use the app
```

---

## Testing Checklist

After launching, verify:

- [ ] App loads without crashing
- [ ] Can type name and register
- [ ] See "Welcome" on home screen
- [ ] "+" button visible
- [ ] Can create a bill
- [ ] Can search users
- [ ] Split calculation correct
- [ ] Can logout
- [ ] Can login as different user
- [ ] Data persists after restart

---

## File Locations

**Project root:**
```
D:\Programming\android_studio\KharchaPani\
```

**App code:**
```
D:\Programming\android_studio\KharchaPani\app\src\main\java\com\example\kharchapani\
```

**Resources:**
```
D:\Programming\android_studio\KharchaPani\app\src\main\res\
```

**Build outputs:**
```
D:\Programming\android_studio\KharchaPani\app\build\
```

---

## Documentation Index

| File | Purpose |
|------|---------|
| README.md | Complete feature overview |
| TESTING_GUIDE.md | Detailed test cases |
| FIREBASE_MIGRATION_GUIDE.md | Firebase setup guide |
| IMPLEMENTATION_SUMMARY.md | What was built |
| IMPLEMENTATION_CHECKLIST.md | Verification list |
| QUICK_START.md | This file |

---

## Success Indicators

You'll know everything is working when:

✅ App installs successfully
✅ You can register a user
✅ Home screen shows "Welcome, [Name]!"
✅ Can create a bill
✅ Can search and add users
✅ Split calculation shows correct amount
✅ Data persists after app restart

---

## Next Steps

### Once App is Running:

1. **Test all features** (see TESTING_GUIDE.md)
2. **Gather feedback** from users
3. **Fix any bugs** found during testing
4. **Polish UI/UX** based on feedback
5. **Prepare Firebase** for online features

### In 2-3 weeks:

Follow **FIREBASE_MIGRATION_GUIDE.md** to:
- Set up Firebase project
- Integrate Firebase Authentication
- Sync bills online
- Add real-time features

---

## Getting Help

### If you get stuck:

1. **Check Logcat** for error messages
2. **Review** TESTING_GUIDE.md
3. **Look at code comments** in the files
4. **Check** README.md for feature details
5. **Search** the code for similar patterns

### Common Questions:

**Q: Why is first build slow?**
A: Gradle downloading dependencies. Normal! ~5-10 min first time.

**Q: Can I test without a physical device?**
A: Yes! Use Android Emulator (built-in).

**Q: Will it work offline?**
A: Yes! Uses local storage. No internet needed until Firebase.

**Q: Can I test with multiple users?**
A: Yes! Logout and register different names. Data saves.

**Q: Is there a web version?**
A: No, Android only (for now).

---

## Pro Tips 💡

1. **Multiple Configurations**
   ```
   Run → Edit Configurations
   Create different run configs for different devices
   ```

2. **Instantly Reload Code**
   ```
   Ctrl + F5 (Running Device Window)
   Or: Run → Attach Debugger to Android Process
   ```

3. **View Database**
   ```
   Tools → Device File Explorer
   Navigate to: /data/data/com.example.kharchapani/shared_prefs/
   ```

4. **Monitor Performance**
   ```
   Tools → Android Profiler
   Watch memory, CPU, network usage
   ```

5. **Easy Reset**
   ```
   Settings → Apps → KharchaPani → Clear Data
   (Resets app to fresh state)
   ```

---

## Cleanup Disk Space

If gradle cache gets large:

```
Windows:
1. Close Android Studio
2. Delete: C:\Users\[YourUsername]\.gradle\caches
3. Delete: C:\Users\[YourUsername]\.android\build-cache
4. Reopen Android Studio
5. Next build will regenerate cache
```

This frees up 2-5GB of space.

---

## Final Checklist Before Testing

- [ ] Android Studio opened
- [ ] Gradle synced
- [ ] Device connected or emulator running
- [ ] Run button ready
- [ ] Logcat open for debugging
- [ ] Documentation open for reference

---

**You're all set! Press Shift+F10 and let's go!** 🎉

**Enjoy your bill-splitting app!** 💰✨

---

*Problems? Check the documentation files or review the code comments!*

