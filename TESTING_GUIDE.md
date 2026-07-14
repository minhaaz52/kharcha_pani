# Testing Guide for KharchaPani App

## Pre-Test Checklist

Before building and running the app, ensure:

✅ Android Studio is up to date
✅ Gradle is properly configured
✅ Physical device or emulator is ready
✅ Internet connection available for Gradle sync

## Build Steps

1. **Open the project in Android Studio**
   ```
   File → Open → Select KharchaPani folder
   ```

2. **Sync Gradle**
   ```
   File → Sync Now
   (or use the floating prompt)
   ```

3. **Build the project**
   ```
   Build → Build Bundle(s)/APK(s) → Build APK(s)
   ```

4. **Run on device**
   ```
   Run → Run 'app' (or press Shift+F10)
   ```

## Test Cases

### Test 1: User Registration
**Steps:**
1. Launch app
2. On SignUp screen, enter name "Alice"
3. Tap "Register"
4. Verify user is logged in on Home screen

**Expected Result:** 
- Home screen shows "Welcome, Alice!"
- No bills initially

### Test 2: Register Multiple Users
**Steps:**
1. Complete Test 1
2. Go back to Home → Tap logout icon (user icon, then logout)
3. Enter name "Bob"
4. Tap "Register"

**Expected Result:**
- Switch to Bob's account
- Bills list is empty (Bob's bills)

---

### Test 3: Create a Simple Bill
**Steps (as Alice):**
1. Logout Bob, re-register/re-login as Alice
2. On Home screen, tap "+" button
3. Enter Bill Title: "Coffee"
4. Enter Amount: "500"
5. Tap "Select Participants"
6. Tap "View Split" (no participants)

**Expected Result:**
- Should show error "Select at least one participant"
- Stay on User Search screen

---

### Test 4: Create Bill with One Participant
**Steps (as Alice):**
1. Continue from Test 3
2. Manual way to add Bob:
   - User Search screen should show Bob if he exists
   - If not, first register Bob (logout and re-register)
3. Tap on "Bob" to select
4. Bob appears as a chip at the top
5. Tap "View Split"

**Expected Result:**
- Split Detail screen shows:
  - Bill: "Coffee"
  - Amount: ₹500
  - Participants: 2 (Alice + Bob)
  - Split: ₹250 each

---

### Test 5: Create Bill and Verify on Home
**Steps:**
1. Continue from Test 4
2. Tap "Create Bill"
3. Verify navigation back to Home
4. Check if bill appears in list

**Expected Result:**
- Bill card shows:
  - Title: "Coffee"
  - Amount: ₹500
  - "2 participants"
  - Recent timestamp (e.g., "just now")

---

### Test 6: Search Users
**Steps:**
1. From Home, tap 👥 (Users icon)
2. User List screen shows
3. Type "Bob" in search
4. Verify results filter

**Expected Result:**
- Shows only "Bob"
- Clear search shows all users

---

### Test 7: Multiple Participant Bill (3 people)
**Prerequisites:** Register 3 users: Alice, Bob, Carol

**Steps:**
1. Login as Alice
2. Create bill:
   - Title: "Lunch"
   - Amount: "3000"
3. Add participants: Bob, Carol
4. View split
5. Tap "Create Bill"

**Expected Result:**
- Split shows 3 rows:
  - Alice: ₹1000
  - Bob: ₹1000
  - Carol: ₹1000
- Bill appears on Alice's Home screen

---

### Test 8: App Restart Persistence
**Steps:**
1. Create a bill (Test 3-5)
2. Close app completely (swipe out)
3. Reopen app

**Expected Result:**
- User remains logged in
- All bills remain visible
- No data loss

---

### Test 9: Navigation Flow
**Steps:**
1. Home → + button → Create Bill
2. Enter details → Select Participants
3. Add users → View Split
4. Create Bill → Back to Home
5. Try each path backward (Back buttons)

**Expected Result:**
- All navigation works smoothly
- No crashes
- Back button properly handles stack

---

### Test 10: Error Cases
**Test 10a: Empty name registration**
- Steps: Leave name empty, tap Register
- Expected: Error message "Name cannot be empty"

**Test 10b: Short name**
- Steps: Type "A", tap Register
- Expected: Error message "Name must be at least 2 characters"

**Test 10c: Empty bill title**
- Steps: Empty title, enter amount, tap Select Participants
- Expected: Error message appears

**Test 10d: Invalid amount**
- Steps: Enter "abc" for amount
- Expected: Error message "Invalid amount"

---

## Testing on Different Devices

### Minimum Specification
- Android API 24 (Android 7.0)
- 100MB free storage
- 2GB RAM

### Recommended To Test
- Phone (portrait orientation)
- Tablet (landscape might need adjustment)
- Different screen sizes (small, normal, large)

---

## Debugging Tips

### View Logs
```
Logcat (Android Studio bottom panel)
```

### Common Issues

1. **"JAVA_HOME not set"**
   - Solution: Set JAVA_HOME environment variable
   - Path: Usually `C:\Program Files\Android\Android Studio\jre`

2. **Build fails with dependency errors**
   - Solution: 
     ```
     Build → Clean Project
     File → Invalidate Caches / Restart
     ```

3. **App crashes on start**
   - Check Logcat for errors
   - Ensure all imports are correct

4. **Data not persisting**
   - Check SharedPreferences is being written
   - Clear app cache: Settings → Apps → Clear Cache

---

## Performance Testing

### Load Testing (Many Bills)
1. Create 50+ bills with different users
2. Verify app stays responsive
3. Check home screen scroll performance

### Memory Usage
- Open Android Profiler (Tools → Android Profiler)
- Monitor memory as you use app
- Should be under 100MB for normal usage

---

## UI/UX Testing Checklist

- [ ] Text is readable
- [ ] Buttons are clickable
- [ ] No overlapping UI elements
- [ ] Colors are consistent
- [ ] App doesn't crash on invalid input
- [ ] Error messages are clear
- [ ] Navigation is intuitive

---

## Final Sign-Off Checklist

- [ ] App installs without errors
- [ ] SignUp works
- [ ] Multiple users can register
- [ ] Bills can be created
- [ ] Split calculations are correct
- [ ] Data persists after restart
- [ ] Search functionality works
- [ ] No crashes during normal use
- [ ] UI looks attractive

---

## Next Steps After Testing

1. **Bug Fixes**: Fix any issues found during testing
2. **Firebase Setup**: Add Firebase project credentials
3. **Cloud Migration**: Migrate from local storage to Firebase
4. **User Testing**: Get feedback from actual users
5. **Feature Enhancements**: Add requested features

---

**Happy Testing! 🚀**

