package com.tasktorch.controllers;

import com.tasktorch.models.Task;
import com.tasktorch.models.TaskManager;
import com.tasktorch.utils.NavigationService;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import com.tasktorch.models.Status;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Controller for the Calendar view.
 * Groups tasks by day for the 7×3 weekly calendar grid and handles button actions.
 */
public class CalendarController {
    @FXML
    private GridPane calendarGrid;
    
    @FXML
    private Button previousWeekButton;
    
    @FXML
    private Button nextWeekButton;
    
    @FXML
    private Label weekLabel;
    
    @FXML
    private Button dashboardButton;
    
    @FXML
    private Button addTaskButton;
    
    @FXML
    private Button settingsButton;
    
    @FXML
    private Button aboutButton;
    
    private TaskManager taskManager;
    private LocalDate currentWeekStart;
    private Map<LocalDate, List<Task>> tasksByDate;
    private static final DateTimeFormatter WEEK_FORMATTER = DateTimeFormatter.ofPattern("MMM dd - MMM dd, yyyy");

    /**
     * Initialize the calendar controller.
     */
    @FXML
    public void initialize() {
        taskManager = new TaskManager();
        currentWeekStart = LocalDate.now().with(DayOfWeek.MONDAY);
        tasksByDate = new HashMap<>();
        
        // Set up navigation buttons
        if (dashboardButton != null) {
            dashboardButton.setOnAction(e -> NavigationService.navigateToDashboard());
        }
        if (addTaskButton != null) {
            addTaskButton.setOnAction(e -> NavigationService.openAddTask());
        }
        if (settingsButton != null) {
            settingsButton.setOnAction(e -> NavigationService.openSettings());
        }
        if (aboutButton != null) {
            aboutButton.setOnAction(e -> NavigationService.openAbout());
        }
        
        loadCalendarData();
        displayCalendar();
        
        if (previousWeekButton != null) {
            previousWeekButton.setOnAction(e -> navigateWeek(-1));
        }
        if (nextWeekButton != null) {
            nextWeekButton.setOnAction(e -> navigateWeek(1));
        }
    }

    /**
     * Load tasks and group them by date.
     */
    private void loadCalendarData() {
        tasksByDate.clear();
        List<Task> allTasks = taskManager.loadTasks();
        LocalDate weekEnd = currentWeekStart.plusDays(6);
        
        // Filter tasks for the current week being displayed
        for (Task task : allTasks) {
            LocalDate dueDate = task.getDueDate();
            if (!dueDate.isBefore(currentWeekStart) && !dueDate.isAfter(weekEnd)) {
                tasksByDate.computeIfAbsent(dueDate, k -> new ArrayList<>()).add(task);
            }
        }
    }

    /**
     * Display the calendar grid.
     */
    private void displayCalendar() {
        calendarGrid.getChildren().clear();
        
        // Update week label
        LocalDate weekEnd = currentWeekStart.plusDays(6);
        weekLabel.setText(currentWeekStart.format(WEEK_FORMATTER) + " - " + weekEnd.format(DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        
        // Display days of the week
        LocalDate date = currentWeekStart;
        for (int day = 0; day < 7; day++) {
            VBox dayBox = new VBox(5);
            dayBox.getStyleClass().add("calendar-day");
            dayBox.setMinHeight(100);
            
            Label dayLabel = new Label(date.format(DateTimeFormatter.ofPattern("E\nMMM dd")));
            dayLabel.getStyleClass().add("calendar-day-header");
            dayBox.getChildren().add(dayLabel);
            
            // Display tasks for this day
            List<Task> dayTasks = tasksByDate.getOrDefault(date, new ArrayList<>());
            for (Task task : dayTasks) {
                if (dayBox.getChildren().size() < 4) { // Limit to 3 tasks per day
                    HBox taskBox = new HBox(5);
                    taskBox.setAlignment(Pos.CENTER_LEFT);
                    taskBox.setPadding(new Insets(2));
                    
                    // Status dot
                    Circle statusDot = new Circle(4);
                    Status status = task.getStatus();
                    if (status == Status.PENDING) {
                        statusDot.setFill(Color.RED);
                    } else if (status == Status.IN_PROGRESS) {
                        statusDot.setFill(Color.web("#FFC107")); // Yellow
                    } else if (status == Status.COMPLETED) {
                        statusDot.setFill(Color.GREEN);
                    }
                    
                    // Task label
                    Label taskLabel = new Label(task.getTitle());
                    taskLabel.getStyleClass().add("calendar-task");
                    taskLabel.setWrapText(true);
                    HBox.setHgrow(taskLabel, Priority.ALWAYS);
                    
                    if (status == Status.COMPLETED) {
                        taskLabel.getStyleClass().add("task-completed");
                    }
                    
                    taskBox.getChildren().addAll(statusDot, taskLabel);
                    
                    // Click to toggle status (single click) or edit (double click)
                    taskBox.setOnMouseClicked(e -> {
                        if (e.getClickCount() == 1) {
                            toggleTaskStatus(task);
                        } else if (e.getClickCount() == 2) {
                            handleTaskClick(task);
                        }
                    });
                    
                    dayBox.getChildren().add(taskBox);
                }
            }
            
            calendarGrid.add(dayBox, day, 0);
            date = date.plusDays(1);
        }
    }

    /**
     * Navigate to previous or next week.
     * 
     * @param direction -1 for previous week, 1 for next week
     */
    private void navigateWeek(int direction) {
        currentWeekStart = currentWeekStart.plusWeeks(direction);
        loadCalendarData();
        displayCalendar();
    }

    /**
     * Handle task button click (double-click to edit).
     * 
     * @param task Task that was clicked
     */
    private void handleTaskClick(Task task) {
        NavigationService.openEditTask(task);
        // Refresh the calendar after closing the edit window
        loadCalendarData();
        displayCalendar();
    }
    
    /**
     * Toggle task completion status.
     * 
     * @param task Task to toggle
     */
    private void toggleTaskStatus(Task task) {
        if (task.getStatus() == Status.COMPLETED) {
            // If completed, toggle to in progress
            task.setStatus(Status.IN_PROGRESS);
        } else if (task.getStatus() == Status.IN_PROGRESS) {
            // If in progress, toggle to completed
            task.setStatus(Status.COMPLETED);
        } else {
            // If pending, toggle to completed
            task.setStatus(Status.COMPLETED);
        }
        
        // Save the updated task
        List<Task> allTasks = taskManager.loadTasks();
        for (int i = 0; i < allTasks.size(); i++) {
            if (allTasks.get(i).getTaskId().equals(task.getTaskId())) {
                allTasks.set(i, task);
                break;
            }
        }
        taskManager.saveTasks(allTasks);
        
        // Refresh the calendar display
        loadCalendarData();
        displayCalendar();
    }

    /**
     * Refresh the calendar view.
     */
    public void refresh() {
        loadCalendarData();
        displayCalendar();
    }
}

