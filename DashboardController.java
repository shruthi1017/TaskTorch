package com.tasktorch.controllers;

import com.tasktorch.models.Status;
import com.tasktorch.models.Task;
import com.tasktorch.models.TaskManager;
import com.tasktorch.utils.NavigationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Callback;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller for the Dashboard view.
 * Loads and filters upcoming tasks for the dashboard and opens details on click.
 */
public class DashboardController {
    @FXML
    @SuppressWarnings("rawtypes")
    private ListView upcomingTasksList;
    
    @FXML
    private Button calendarButton;
    
    @FXML
    private Button addTaskButton;
    
    @FXML
    private Button settingsButton;
    
    @FXML
    private Button aboutButton;
    
    private TaskManager taskManager;
    private ObservableList<Task> upcomingTasks;
    private List<Task> allTasks;
    private List<Task> displayedTasks; // Keep track of displayed tasks for click handling

    /**
     * Initialize the dashboard controller.
     */
    @FXML
    public void initialize() {
        taskManager = new TaskManager();
        upcomingTasks = FXCollections.observableArrayList();
        displayedTasks = new ArrayList<>();
        @SuppressWarnings("unchecked")
        ListView<Task> taskListView = (ListView<Task>) upcomingTasksList;
        taskListView.setItems(upcomingTasks);
        taskListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        
        // Set up custom cell factory for status dots
        taskListView.setCellFactory(new Callback<ListView<Task>, ListCell<Task>>() {
            @Override
            public ListCell<Task> call(ListView<Task> param) {
                return new TaskListCell();
            }
        });
        
        // Set up navigation buttons
        if (calendarButton != null) {
            calendarButton.setOnAction(e -> NavigationService.navigateToCalendar());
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
        
        loadUpcomingTasks();
    }
    
    /**
     * Custom ListCell for displaying tasks with status dots.
     */
    private class TaskListCell extends ListCell<Task> {
        private HBox hbox;
        private Circle statusDot;
        private Label taskLabel;
        
        public TaskListCell() {
            super();
            hbox = new HBox(10);
            hbox.setAlignment(Pos.CENTER_LEFT);
            hbox.setPadding(new Insets(5, 10, 5, 10));
            
            statusDot = new Circle(6);
            statusDot.setFill(Color.TRANSPARENT);
            
            taskLabel = new Label();
            taskLabel.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(taskLabel, Priority.ALWAYS);
            
            hbox.getChildren().addAll(statusDot, taskLabel);
            
            // Handle click to toggle completion
            setOnMouseClicked(event -> {
                if (event.getClickCount() == 1 && !isEmpty()) {
                    Task task = getItem();
                    if (task != null) {
                        toggleTaskStatus(task);
                    }
                }
            });
        }
        
        @Override
        protected void updateItem(Task task, boolean empty) {
            super.updateItem(task, empty);
            
            if (empty || task == null) {
                setGraphic(null);
                setText(null);
            } else {
                // Set status dot color
                Status status = task.getStatus();
                if (status == Status.PENDING) {
                    statusDot.setFill(Color.RED);
                } else if (status == Status.IN_PROGRESS) {
                    statusDot.setFill(Color.web("#FFC107")); // Yellow
                } else if (status == Status.COMPLETED) {
                    statusDot.setFill(Color.GREEN);
                }
                
                // Set task text with strikethrough if completed
                String taskText = task.getSummary();
                taskLabel.setText(taskText);
                
                if (status == Status.COMPLETED) {
                    taskLabel.getStyleClass().add("task-completed");
                } else {
                    taskLabel.getStyleClass().remove("task-completed");
                }
                
                setGraphic(hbox);
                setText(null);
            }
        }
    }

    /**
     * Load and filter upcoming tasks.
     */
    private void loadUpcomingTasks() {
        upcomingTasks.clear();
        displayedTasks.clear();
        allTasks = taskManager.loadTasks();
        LocalDate today = LocalDate.now();
        LocalDate twoWeeksFromNow = today.plusDays(14);

        // Show all tasks (including completed) due within 2 weeks (past or future)
        LocalDate twoWeeksAgo = today.minusDays(14);
        for (Task task : allTasks) {
            LocalDate dueDate = task.getDueDate();
            // Include tasks from 2 weeks ago to 2 weeks from now
            if ((dueDate.isEqual(twoWeeksAgo) || dueDate.isAfter(twoWeeksAgo)) && 
                (dueDate.isBefore(twoWeeksFromNow) || dueDate.isEqual(twoWeeksFromNow))) {
                upcomingTasks.add(task);
                displayedTasks.add(task);
            }
        }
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
        allTasks = taskManager.loadTasks();
        for (int i = 0; i < allTasks.size(); i++) {
            if (allTasks.get(i).getTaskId().equals(task.getTaskId())) {
                allTasks.set(i, task);
                break;
            }
        }
        taskManager.saveTasks(allTasks);
        
        // Refresh the display
        loadUpcomingTasks();
    }

    /**
     * Handle task selection to open details (double-click).
     * 
     * @param event Mouse event
     */
    @FXML
    private void handleTaskClick(MouseEvent event) {
        if (event.getClickCount() == 2) {
            @SuppressWarnings("unchecked")
            ListView<Task> taskListView = (ListView<Task>) upcomingTasksList;
            int selectedIndex = taskListView.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0 && selectedIndex < displayedTasks.size()) {
                Task selectedTask = displayedTasks.get(selectedIndex);
                openTaskDetails(selectedTask);
            }
        }
    }

    /**
     * Open task details/edit view.
     * 
     * @param task Task to display details for
     */
    private void openTaskDetails(Task task) {
        NavigationService.openEditTask(task);
        // Refresh the dashboard after closing the edit window
        loadUpcomingTasks();
    }

    /**
     * Refresh the dashboard.
     */
    @FXML
    public void refresh() {
        loadUpcomingTasks();
    }
}

