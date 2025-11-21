# TodoTracker - Android To-Do List Application

## Project Overview

TodoTracker is built with Jetpack Compose that allows users to efficiently manage their daily tasks.

---

## Implementation Description

**Core Technologies:**
- **Jetpack Compose**
- **Material Design 3**
- **MVVM Architecture**
- **Kotlin Flows & StateFlow**
- **Navigation Compose**

**Key Components:**
1. **TaskViewModel**: Centralized state management using MutableStateFlow and StateFlow with reactive data streams
2. **Task Model**: Data class representing task entities with properties (id, title, description, completion status, due date)
3. **Three Main Screens**:
   - Home Screen (Task List)
   - Add Task Screen
   - Task Details Screen

### Core Features Implementation

#### 1. **Home Screen (Task List)**
- Displays all tasks in a scrollable LazyColumn
- Each task item shows:
  - Title with strike-through effect when completed
  - Description preview
  - Checkbox for quick completion toggle
  - Due date indicator with overdue warnings (red text)
- **Swipe-to-Delete**: Implemented using `SwipeToDismissBox` with smooth animations
- Floating Action Button (FAB) for quick task creation

#### 2. **Add Task Screen**
- Input fields with Material3 OutlinedTextField components
- **Title validation**: Required field with error state handling
- **Description field**: Optional
- **Due Date Picker**: Material3 DatePickerDialog for selecting task deadlines
- Auto-navigation back to Home after successful task creation
- Real-time validation with visual feedback

#### 3. **Task Details Screen**
- Full task information display in organized cards
- Toggle switch for completion status with immediate ViewModel updates
- Due date display with overdue status indicators
- Swipe to delete for removing tasks

#### 4. **Shared ViewModel Architecture**
- Single TaskViewModel instance shared across all screens

---

## Custom Functionalities Added

### 1. **Advanced Filtering System**
- **Three filter modes**: All Tasks, Pending Only, Completed Only
- Implemented using FilterChip components with selected state

### 2. **Task Statistics Dashboard**
- **Real-time statistics card** displaying:
  - Total tasks count
  - Completed tasks count
  - Pending tasks count
  - Overdue tasks count (shown in red with error styling)
- Automatically updates as tasks change
- Color-coded for quick visual recognition
- Dividers between stats for clarity

### 3. **Real-time Search Functionality**
- **Live filtering** as user types (case-insensitive)
- Searches through task titles instantly
- Empty state messages adapt to show "No tasks match [query]"

### 4. **Due Date Management**
- **DatePicker dialog** for selecting task due dates
- Tasks can be created with or without due dates (optional)
- Due date display on task cards with calendar icon
- **Overdue detection**: Tasks with past due dates show in red text
- Smart sorting based on due dates


## App Screenshots

### Screenshot 1: Home Screen with Task List
![Home Screen](Screenshot_20251015_172047.png)
---

### Screenshot 2: Home Screen with "Pending" Filtering
![Statistics and Filters](Screenshot_20251015_172113.png)
---

### Screenshot 3: Task Detail Screen
![Add Task](Screenshot_20251015_174522.png)
---

### Screenshot 4: Add Task Screen
![Task Details](Screenshot_20251015_172133.png)
---

## Project Structure

```
app/src/main/java/com/example/todotracker/
├── model/
│   ├── Task.kt                 # Task data class
│   └── TaskFilter.kt           # Filter & Sort enums
├── viewmodel/
│   └── TaskViewModel.kt        # Centralized state management
├── screens/
│   ├── HomeScreen.kt           # Main task list screen
│   ├── AddTaskScreen.kt        # Task creation screen
│   └── TaskDetailsScreen.kt    # Task details screen
├── navigation/
│   ├── Screen.kt               # Navigation routes
│   └── AppNavigation.kt        # Navigation graph
└── MainActivity.kt             # App entry point
```

---
**Developer Notes:**
- Built with Android Studio
- Target SDK: Latest
- Minimum SDK: 24 (Android 7.0)
- Language: Kotlin
- UI Framework: Jetpack Compose
