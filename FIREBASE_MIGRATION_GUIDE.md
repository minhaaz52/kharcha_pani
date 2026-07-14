# Firebase Integration Guide (Future Reference)

This document provides guidance for migrating from local SharedPreferences storage to Firebase when you're ready.

## Current Architecture

```
LocalStorage (SharedPreferences)
    ↓
Repository Layer
    ↓
ViewModel Layer
    ↓
UI Composables
```

## Firebase Architecture (Target)

```
Firebase (Realtime DB / Firestore)
    ↓
Repository Layer (Modified)
    ↓
ViewModel Layer (No change needed)
    ↓
UI Composables (No change needed)
```

## Benefits of This Approach

The current code is designed to make Firebase migration easy:
- ✅ **Repository Pattern**: All data access goes through repositories
- ✅ **Storage Abstraction**: Storage logic is isolated in SharedPrefStorage
- ✅ **ViewModel Independence**: ViewModels don't know about storage implementation
- ✅ **UI Decoupling**: UI only talks to ViewModels

## Migration Steps

### Step 1: Add Firebase Dependencies

Add to `gradle/libs.versions.toml`:
```toml
[versions]
# ... existing versions ...
firebase = "33.1.1"  # Latest Firebase version

[libraries]
# ... existing libraries ...
firebase-bom = { group = "com.google.firebase", name = "firebase-bom", version.ref = "firebase" }
firebase-database = { group = "com.google.firebase", name = "firebase-database-ktx" }
firebase-auth = { group = "com.google.firebase", name = "firebase-auth-ktx" }
firebase-firestore = { group = "com.google.firebase", name = "firebase-firestore-ktx" }
```

Add to `app/build.gradle.kts`:
```kotlin
dependencies {
    // ... existing dependencies ...
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.database)
    implementation(libs.firebase.auth)
    implementation(libs.firebase.firestore)
}
```

### Step 2: Create Firebase Storage Interface

Create `FirebaseStorage.kt` that implements the same interface as `SharedPrefStorage`:

```kotlin
class FirebaseStorage(private val userId: String) {
    private val database = Firebase.database.reference
    
    fun saveUsers(users: List<User>) {
        database.child("users").setValue(users)
    }
    
    fun getUsers(): List<User> {
        // Read from Firebase
    }
    
    // ... other methods ...
}
```

### Step 3: Modify Repository Layer

Update repositories to accept either storage implementation:

```kotlin
class UserRepository(private val storage: Any) {
    // Works with both SharedPrefStorage and FirebaseStorage
    // if they implement the same interface
}
```

Or use interface-based approach:

```kotlin
interface IStorage {
    fun saveUsers(users: List<User>)
    fun getUsers(): List<User>
    // ... other methods ...
}

class SharedPrefStorage(context: Context) : IStorage { ... }
class FirebaseStorage(userId: String) : IStorage { ... }
```

### Step 4: Update MainActivity

Replace in MainActivity:

```kotlin
// Before (Local Storage)
val storage = SharedPrefStorage(this)

// After (Firebase)
val storage = FirebaseStorage(currentUserId)
```

### Step 5: Add User Authentication

```kotlin
class AuthViewModel(
    private val userRepository: UserRepository,
    private val auth: FirebaseAuth = Firebase.auth
) : ViewModel() {
    
    fun signUpWithFirebase(email: String, password: String, name: String) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    // Save user profile with name
                    userRepository.registerUser(name)
                }
            }
    }
}
```

## Data Structure in Firebase

### Firestore Example

```
/users
  /userId1
    - id: "userId1"
    - name: "Alice"
    - email: "alice@example.com"
    - createdAt: 1234567890000

/bills
  /billId1
    - id: "billId1"
    - title: "Dinner"
    - amount: 5000.0
    - createdBy: "userId1"
    - participants: ["userId1", "userId2"]
    - createdAt: 1234567890000
```

### Realtime Database Example

```
bills/
  billId1/
    title: "Dinner"
    amount: 5000.0
    createdBy: "userId1"
    participants: {
      userId1: true,
      userId2: true
    }
    createdAt: 1234567890000

users/
  userId1/
    name: "Alice"
    email: "alice@example.com"
    createdAt: 1234567890000
```

## Recommended Approach: Firestore + Firebase Auth

**Why Firestore?**
- Better querying capabilities
- Native Kotlin support
- Easier to structure data
- Scales better with users

## Migration Timeline

1. **Phase 1** (Week 1): Add Firebase dependencies and basic setup
2. **Phase 2** (Week 2): Create Firebase storage implementation
3. **Phase 3** (Week 3): Test parallel with local storage
4. **Phase 4** (Week 4): Switch to Firebase, deprecate local storage
5. **Phase 5**: Add advanced Firebase features (messaging, analytics)

## Fallback Strategy

Keep both implementations until you're confident:

```kotlin
class HybridStorage(
    private val local: SharedPrefStorage,
    private val remote: FirebaseStorage
) {
    // Use remote first, fallback to local if offline
}
```

## Offline Support

Firebase automatically caches writes and syncs when online. For KharchaPani:

```kotlin
// Enable offline persistence in Firebase
Firebase.firestore.firestoreSettings = firestoreSettings {
    isPersistenceEnabled = true
}
```

## Real-Time Updates with LiveData

```kotlin
class BillViewModel(
    private val repository: BillRepository,
) : ViewModel() {
    
    private val _bills = MutableLiveData<List<Bill>>()
    val bills: LiveData<List<Bill>> = _bills
    
    init {
        // Listen for real-time changes
        repository.getBillsRealtime { billsList ->
            _bills.value = billsList
        }
    }
}
```

## Security Rules for Firestore

```json
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /users/{userId} {
      allow read, write: if request.auth.uid == userId;
    }
    
    match /bills/{billId} {
      allow read: if request.auth.uid in resource.data.participants;
      allow create: if request.auth.uid == request.resource.data.createdBy;
      allow update, delete: if request.auth.uid == resource.data.createdBy;
    }
  }
}
```

## Testing Firebase Integration

Use Firebase Emulator Suite during development:
```bash
firebase emulators:start
```

## Potential Enhancements with Firebase

1. **Real-Time Collaboration**
   - See when friends split bills
   - Real-time bill updates

2. **Cloud Functions**
   - Auto-send notifications when added to bill
   - Calculate settlement amounts

3. **Cloud Messaging**
   - Push notifications for bill creation
   - Reminder notifications

4. **Analytics**
   - Track app usage patterns
   - Understand user behavior

5. **Cloud Storage**
   - Store bill images/receipts
   - User profile pictures

## Rollback Plan

If Firebase has issues:
1. Switch back to `SharedPrefStorage` in MainActivity
2. Keep local data as backup
3. Gradually re-migrate when issues resolved

## Cost Considerations

Firebase free tier includes:
- ✅ 1GB Realtime Database
- ✅ 1GB Cloud Firestore
- ✅ 10GB Cloud Storage
- ✅ Unlimited logins
- ⚠️ Charges apply after free tier

Estimated monthly cost for 1000 active users: $5-10 (very reasonable)

## Troubleshooting Firebase Issues

### Common Issues

1. **Authentication errors**
   - Check Firebase project ID
   - Verify API keys in google-services.json
   - Check SHA-1 fingerprint

2. **Data not syncing**
   - Check internet connection
   - Verify Firestore rules
   - Check user permissions

3. **Performance issues**
   - Optimize Firestore queries
   - Add proper indexes
   - Limit real-time listeners

---

## Summary

The current code architecture makes Firebase migration straightforward. When ready:
1. Create Firebase equivalent of `SharedPrefStorage`
2. Update `MainActivity` to use Firebase version
3. Everything else stays the same!

**Estimated Migration Time: 3-4 weeks**
**Difficulty Level: Medium**
**Recommended to do after: Initial app release & user feedback**

---

For more information, visit:
- [Firebase for Android](https://firebase.google.com/docs/android/setup)
- [Cloud Firestore](https://firebase.google.com/docs/firestore)
- [Firebase Authentication](https://firebase.google.com/docs/auth)

