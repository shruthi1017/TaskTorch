package com.tasktorch.utils;

import com.tasktorch.models.Theme;
import com.tasktorch.models.TaskManager;
import com.tasktorch.models.UserSettings;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.List;

/**
 * Service for managing theme application across the application.
 */
public class ThemeService {
    private static final String LIGHT_STYLESHEET = "/styles.css";
    private static final String DARK_STYLESHEET = "/dark-mode.css";
    private static Theme currentTheme = Theme.LIGHT;
    
    /**
     * Apply theme to a scene.
     * 
     * @param scene Scene to apply theme to
     */
    public static void applyTheme(Scene scene) {
        if (scene == null) {
            return;
        }
        
        // Remove existing theme stylesheets
        List<String> stylesheets = scene.getStylesheets();
        stylesheets.removeIf(s -> s.contains("styles.css") || s.contains("dark-mode.css"));
        
        // Add the appropriate stylesheet
        if (currentTheme == Theme.DARK) {
            scene.getStylesheets().add(ThemeService.class.getResource(DARK_STYLESHEET).toExternalForm());
        } else {
            scene.getStylesheets().add(ThemeService.class.getResource(LIGHT_STYLESHEET).toExternalForm());
        }
    }
    
    /**
     * Apply theme to a stage (applies to its scene).
     * 
     * @param stage Stage to apply theme to
     */
    public static void applyTheme(Stage stage) {
        if (stage != null && stage.getScene() != null) {
            applyTheme(stage.getScene());
        }
    }
    
    /**
     * Load theme from settings and set as current theme.
     */
    public static void loadTheme() {
        TaskManager taskManager = new TaskManager();
        UserSettings settings = taskManager.loadSettings();
        currentTheme = settings.getTheme();
    }
    
    /**
     * Set the current theme and apply it to all open windows.
     * 
     * @param theme Theme to set
     */
    public static void setTheme(Theme theme) {
        if (theme != null) {
            currentTheme = theme;
            
            // Apply to primary stage if available
            if (NavigationService.getPrimaryStage() != null) {
                applyTheme(NavigationService.getPrimaryStage());
            }
        }
    }
    
    /**
     * Get the current theme.
     * 
     * @return Current theme
     */
    public static Theme getCurrentTheme() {
        return currentTheme;
    }
}

