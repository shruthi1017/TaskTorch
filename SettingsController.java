package com.tasktorch.controllers;

import com.tasktorch.models.Theme;
import com.tasktorch.models.UserSettings;
import com.tasktorch.models.TaskManager;
import com.tasktorch.utils.ThemeService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

/**
 * Controller for the Settings view.
 * Loads/saves user settings, theme selection, and reminders.
 */
public class SettingsController {
    @FXML
    private ComboBox<Theme> themeComboBox;
    
    @FXML
    private CheckBox dailyReminderCheckBox;
    
    @FXML
    private Spinner<Integer> remindDaysSpinner;
    
    @FXML
    private Button saveButton;
    
    @FXML
    private Button cancelButton;
    
    private TaskManager taskManager;
    private UserSettings currentSettings;

    /**
     * Initialize the settings controller.
     */
    @FXML
    public void initialize() {
        taskManager = new TaskManager();
        
        // Initialize theme combo box
        themeComboBox.getItems().addAll(Theme.values());
        
        // Initialize spinner for reminder days (1-30 days)
        SpinnerValueFactory.IntegerSpinnerValueFactory factory = 
            new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 30, 1);
        remindDaysSpinner.setValueFactory(factory);
        
        // Load current settings
        loadSettings();
        
        // Set up button handlers
        saveButton.setOnAction(e -> handleSave());
        cancelButton.setOnAction(e -> handleCancel());
    }

    /**
     * Load user settings from file.
     */
    private void loadSettings() {
        currentSettings = taskManager.loadSettings();
        
        themeComboBox.setValue(currentSettings.getTheme());
        dailyReminderCheckBox.setSelected(currentSettings.isDailyReminder());
        remindDaysSpinner.getValueFactory().setValue(currentSettings.getRemindDaysBeforeDue());
    }

    /**
     * Handle save button click.
     */
    private void handleSave() {
        UserSettings settings = new UserSettings();
        Theme selectedTheme = themeComboBox.getValue();
        settings.setTheme(selectedTheme);
        settings.setDailyReminder(dailyReminderCheckBox.isSelected());
        settings.setRemindDaysBeforeDue(remindDaysSpinner.getValue());
        
        taskManager.saveSettings(settings);
        
        // Apply the new theme
        ThemeService.setTheme(selectedTheme);
        
        // Show success message
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Settings Saved");
        alert.setHeaderText(null);
        alert.setContentText("Your settings have been saved successfully.");
        alert.showAndWait();
        
        closeWindow();
    }

    /**
     * Handle cancel button click.
     */
    private void handleCancel() {
        closeWindow();
    }

    /**
     * Close the window.
     */
    private void closeWindow() {
        Stage stage = (Stage) saveButton.getScene().getWindow();
        stage.close();
    }
}

