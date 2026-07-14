# KharchaPani - Bill Splitting App

## Project Overview

KharchaPani is a simple but attractive bill-splitting app built with Kotlin and Jetpack Compose. It allows users to register, create bills, add participants, and automatically calculate how much each person owes.

## Features

### ✅ Current Features

1. **User Registration**
   - Simple sign-up screen with just name entry
   - Validation for non-empty names (minimum 2 characters)
   - User persistence with local storage

2. **Bill Management**
   - Create bills with title and amount
   - Add bill descriptions and amounts
   - Track who created the bill

3. **Bill Splitting**
   - Search and select multiple users to split the bill
   - View split preview before creating the bill
   - Equal split calculation (splits bill amount evenly among participants)

4. **User Management**
   - View all registered users
   - Search for users by name
   - User list display with participant count

5. **Local Storage**
   - All data stored locally using SharedPreferences
   - Persistent storage across app sessions
   - JSON-based serialization

6. **UI/UX**
   - Material 3 design system with custom green theme (money-themed colors)
   - Responsive layouts with proper spacing
   - Intuitive navigation flow

## Project Structure

```
KharchaPani/
├── app/src/main/java/com/example/kharchapani/
│   ├── data/
│   │   ├── models/
│   │   │   ├── User.kt          - User data model
│   │   │   ├── Bill.kt          - Bill and BillSplit models
│   │   │   └── AppState.kt      - Global app state
│   │   ├── repository/
│   │   │   ├── UserRepository.kt - User business logic
│   │   │   └── BillRepository.kt - Bill business logic
│   │   └── storage/
│   │       └── SharedPrefStorage.kt - Local storage layer
│   ├── ui/
│   │   ├── screens/
│   │   │   ├── SignUpScreen.kt         - User registration
│   │   │   ├── HomeScreen.kt           - Main dashboard
│   │   │   ├── BillCreationScreen.kt   - Create new bill
│   │   │   ├── UserSearchScreen.kt     - Search & select users
│   │   │   ├── SplitDetailScreen.kt    - Preview split amount
│   │   │   └── UserListScreen.kt       - View all users
│   │   ├── components/
│   │   │   ├── BillCard.kt             - Bill display card
│   │   │   ├── UserListItem.kt         - User list item
│   │   │   ├── BillParticipantChip.kt  - Selected user chip
│   │   │   └── SplitAmountRow.kt       - Split amount display
│   │   ├── theme/
│   │   │   ├── Color.kt     - Custom green color scheme
│   │   │   ├── Theme.kt     - Material3 theme setup
│   │   │   └── Type.kt      - Typography
│   │   └── viewmodel/
│   │       ├── AuthViewModel.kt  - User authentication logic
│   │       ├── BillViewModel.kt  - Bill management logic
│   │       └── UserViewModel.kt  - User search & listing
│   ├── navigation/
│   │   └── AppNavigation.kt - Navigation routing
│   └── MainActivity.kt      - App entry point
```

## Data Models

### User
```kotlin
data class User(
    val id: String,
    val name: String,
    val createdAt: Long
)
```

### Bill
```kotlin
data class Bill(
    val id: String,
    val title: String,
    val amount: Double,
    val createdBy: String,
    val participants: List<String>,
    val createdAt: Long
)
```

### BillSplit
```kotlin
data class BillSplit(
    val userId: String,
    val userName: String,
    val amount: Double
)
```

## Navigation Flow

```
SignUp Screen
    ↓
Home Screen (Dashboard with bills list)
    ├→ Bill Creation Screen
    │   ↓
    ├→ User Search Screen (Select participants)
    │   ↓
    ├→ Split Detail Screen (Preview & Create)
    │   ↓
    └→ Back to Home
    
    ├→ User List Screen (View all users)
    └→ Logout (Back to SignUp)
```

## Key Components Explained

### AuthViewModel
- Manages user registration and login state
- Validates user input
- Handles current user persistence

### BillViewModel
- Manages bill creation and retrieval
- Calculates bill splits
- Manages participant selection

### UserViewModel
- Manages user search functionality
- Provides filtered user lists
- Handles user data retrieval

### SharedPrefStorage
- Persists data to SharedPreferences
- Handles JSON serialization/deserialization
- Manages current user ID

## How to Use

### 1. First Time Setup
- Launch the app
- Enter your name on the Sign-Up screen
- Tap "Register" to continue

### 2. Create a Bill
- Tap the "+" FAB button on Home screen
- Enter bill title (e.g., "Dinner", "Hotel")
- Enter total amount (₹)
- Tap "Select Participants"

### 3. Add Participants
- Search for users by name (optional)
- Tap on users to select/deselect them
- Selected users appear as chips at the top
- Tap "View Split" to see the breakdown

### 4. Review and Create
- Review the split breakdown
- See how much each person owes
- Tap "Create Bill" to finalize

### 5. View Bills
- Bills appear on the Home screen
- Shows: Bill name, total amount, participants count, creation date

### 6. View All Users
- Tap the users icon (👥) on top bar
- See all registered users
- Search for specific users

## Color Scheme

- **Primary**: Green (#2E7D32) - Represents money
- **Secondary**: Dark Grey (#5D4037)
- **Tertiary**: Teal (#00796B)
- **Background**: Light Grey (#FAFAFA)

This theme is applied automatically based on device's dark mode setting.

## Local Storage Details

All data is stored in SharedPreferences as JSON strings:
- **Key: "users"** - List of all registered users
- **Key: "bills"** - List of all bills
- **Key: "current_user_id"** - Currently logged-in user ID

## Future Enhancements (When Firebase Integration)

1. **Firebase Realtime Database**
   - Sync bills and users across devices
   - Real-time updates when bills are created

2. **Firebase Authentication**
   - Secure user authentication
   - Multi-device support

3. **Cloud Firestore**
   - Better data querying and filtering
   - Transaction support for bill settlements

4. **Additional Features Coming**
   - Custom split percentages (not equal split)
   - Bill settlement tracking
   - Payment reminders
   - Export bills to PDF
   - User profiles
   - Bill history and analytics
   - Expense categories
   - Group management

## Dependencies

- **androidx.compose** - UI framework
- **androidx.navigation** - Navigation between screens
- **androidx.lifecycle** - ViewModel support
- **Material 3** - Design system

## Installation & Running

1. Open project in Android Studio
2. Sync Gradle
3. Install on emulator or physical device
4. Grant necessary permissions (storage access if needed)

## Testing the App

### Test Scenario 1: Basic Bill Split
1. Register as "Alice"
2. Register as "Bob" (create second account by browsing files)
3. Create bill "Dinner" for ₹3000
4. Add "Bob" as participant
5. Each pays ₹1500

### Test Scenario 2: Multiple Users
1. Register multiple users
2. Create bills with different participant counts
3. Verify calculations are correct

## Known Limitations (Local Storage Version)

1. Data limited to single device
2. No real-time sync between users
3. No authentication security
4. Manual user registration only
5. No bill settlement tracking

## File Sizes and Performance

- SharedPreferences JSON serialization is efficient for small-medium data sets
- App starts quickly with instant data access
- Will need migration to Firebase/Room DB for large user bases

## Troubleshooting

### App crashes on startup
- Clear app cache and data
- Reinstall the app

### Users not appearing in search
- Ensure users are registered first
- Check search query spelling

### Split calculation seems wrong
- Verify number of participants selected
- Check bill amount entered correctly

## Code Quality

- **Type-safe**: Full Kotlin with Jetpack Compose
- **State Management**: Proper ViewModel usage
- **Separation of Concerns**: Clear layering (data/repository/UI)
- **Composable Components**: Reusable UI components
- **Error Handling**: Validation at multiple levels

## Notes for Developer

- All ViewModels use Compose State for reactive UI
- Navigation uses sealed classes for type safety
- Data persistence abstracted in repository layer
- Easy to swap SharedPreferences for Firebase/Room

---

**Ready to test? Install on a device/emulator and start splitting bills!** 💰

