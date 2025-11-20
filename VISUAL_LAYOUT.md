# TaskTorch - Visual Layout Description

## Application Overview
- **Window Size**: 900×700 pixels (main views)
- **Theme**: Default JavaFX theme (can be switched to dark mode via settings)

---

## 1. Dashboard View

**Layout**: BorderPane with top navigation bar and center content area

### Top Section:
```
┌────────────────────────────────────────────────────────────────┐
│ TaskTorch                    [Dashboard] [Calendar] [Add Task] [Settings] │
└────────────────────────────────────────────────────────────────┘
```
- **TaskTorch** title (24px, bold) on the left
- Navigation buttons on the right: Dashboard (refresh), Calendar View, Add Task, Settings

### Center Section:
```
┌────────────────────────────────────────────────────────────────┐
│ Upcoming Tasks                                                 │
│ ┌──────────────────────────────────────────────────────────┐ │
│ │ • Task 1 (CS 3443) - 5 days remaining - HIGH             │ │
│ │ • Task 2 (MATH) - Due today - MEDIUM                     │ │
│ │ • Task 3 (PHYSICS) - 3 days overdue - LOW                │ │
│ │                                                           │ │
│ │ (scrollable list of upcoming tasks)                      │ │
│ └──────────────────────────────────────────────────────────┘ │
└────────────────────────────────────────────────────────────────┘
```
- **Upcoming Tasks** heading (18px, bold)
- ListView showing task summaries
- Double-click any task to open Edit Task window

---

## 2. Calendar View

**Layout**: BorderPane with navigation header and weekly grid

### Top Section:
```
┌────────────────────────────────────────────────────────────────┐
│ TaskTorch                    [Dashboard] [Add Task] [Settings] │
│                                                                │
│      [< Previous Week]  Dec 16 - Dec 22, 2024  [Next Week >]  │
└────────────────────────────────────────────────────────────────┘
```
- Same navigation bar as Dashboard
- Week navigation: Previous/Next week buttons with date range label

### Center Section (7×3 Grid):
```
┌────────────────────────────────────────────────────────────────────┐
│ Mon      Tue      Wed      Thu      Fri      Sat      Sun         │
│ Dec 16   Dec 17   Dec 18   Dec 19   Dec 20   Dec 21   Dec 22      │
├──────────┬──────────┬──────────┬──────────┬──────────┬──────────┬──────────┤
│ [Task 1] │ [Task 3] │          │ [Task 2] │          │          │          │
│          │          │          │          │          │          │          │
│          │          │          │          │          │          │          │
└──────────┴──────────┴──────────┴──────────┴──────────┴──────────┴──────────┘
```
- 7 columns (Monday through Sunday)
- Day headers showing day name and date
- Task buttons in grid cells (up to 3 rows per day)
- Click task button to open Edit Task window

---

## 3. Add/Edit Task Window

**Layout**: Modal dialog window (600×500px), VBox with form

```
┌────────────────────────────────────────────────────┐
│ Add/Edit Task                                       │
│                                                     │
│ Title:          [____________________________]      │
│ Due Date:       [📅 Date Picker]                   │
│ Class:          [Dropdown ▼]                       │
│ Priority:       [LOW | MEDIUM | HIGH ▼]            │
│ Status:         [PENDING | IN_PROGRESS | COMPLETED ▼] │
│ Notes:          ┌──────────────────────────┐       │
│                 │                          │       │
│                 │ (text area)              │       │
│                 │                          │       │
│                 └──────────────────────────┘       │
│                                                     │
│ [Delete]                              [Cancel] [Save] │
└────────────────────────────────────────────────────┘
```
- **Title**: Large heading "Add/Edit Task"
- **Form fields**: 
  - Title (text field)
  - Due Date (date picker with calendar icon)
  - Class (dropdown combo box)
  - Priority (LOW/MEDIUM/HIGH dropdown)
  - Status (PENDING/IN_PROGRESS/COMPLETED dropdown)
  - Notes (multi-line text area)
- **Buttons**: 
  - Delete (red, only visible when editing)
  - Cancel (standard)
  - Save (blue)

---

## 4. Settings Window

**Layout**: Modal dialog window (500×400px), VBox with settings

```
┌────────────────────────────────────────────┐
│ Settings                                    │
│                                             │
│ Theme:                [Light | Dark ▼]     │
│                                             │
│ Daily Reminder:       [✓] Checkbox         │
│                                             │
│ Remind Days Before Due: [▲ 1 ▼]            │
│                                             │
│                              [Cancel] [Save] │
└────────────────────────────────────────────┘
```
- **Theme selector**: ComboBox (Light/Dark)
- **Daily Reminder**: Checkbox (enabled/disabled)
- **Remind Days Before Due**: Spinner (1-30 days)
- **Buttons**: Cancel and Save (blue)

---

## Visual Features

### Colors:
- **Primary buttons**: Blue background (#4444ff), white text
- **Delete button**: Red background (#ff4444), white text
- **Standard buttons**: Default gray/white

### Typography:
- **Main title**: 24px, bold
- **Section headings**: 18px, bold
- **Week label**: 16px, bold
- **Form labels**: Standard size

### Spacing:
- **Padding**: 20px around main content areas
- **Gap between elements**: 10-15px
- **Grid gaps**: 10px (horizontal and vertical)

---

## Navigation Flow

1. **Dashboard** → Click "Add Task" → Opens Add Task window
2. **Dashboard** → Click "Calendar View" → Switches to Calendar
3. **Dashboard** → Double-click task → Opens Edit Task window
4. **Calendar** → Click task button → Opens Edit Task window
5. **Calendar** → Click "Dashboard" → Returns to Dashboard
6. **Any view** → Click "Settings" → Opens Settings window

---

## To See It Live:

Run the application with:
```bash
cd "/Users/shruthisenthilarasu/Downloads/Task Torch"
mvn clean javafx:run
```

Or compile and run manually:
```bash
mvn clean compile
mvn javafx:run
```

