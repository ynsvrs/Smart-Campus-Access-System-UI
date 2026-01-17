# Smart Campus Access System UI
## Mobile application for managing campus access permissions using Kotlin and Jetpack Compose.
### Features

- 4 Screens: People list, person details, facilities list, assign access
- Role-Based Access: Students (Level 1), Lecturers (Level 2), Staff (Level 3-4)
- Permission Management: Grant and revoke access to facilities
- Real-Time Updates: UI immediately reflects permission changes

### Tech Stack

- Language: Kotlin
- UI: Jetpack Compose with Material3
- Navigation: Navigation Compose
- State: In-memory with remember and mutableStateOf
- Architecture: Clean separation of domain model and UI

### How to Run
- Clone the repository

```
git clone https://github.com/YOUR_USERNAME/SmartCampusAccessSystem.git
```
- Open in Android Studio
Sync Gradle and run on emulator/device (Min SDK 24)

### Usage

- View list of people on main screen
- Tap a person to see their details and permissions
- Tap "Assign" to manage access to facilities
- Grant/Revoke access with buttons - UI updates instantly
- Use "Facilities" button to view all available facilities