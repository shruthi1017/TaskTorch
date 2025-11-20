package com.tasktorch.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * Controller for the About page.
 * Displays information about how to use TaskTorch.
 */
public class AboutController {
    @FXML
    private Button closeButton;
    
    /**
     * Initialize the About controller.
     */
    @FXML
    public void initialize() {
        if (closeButton != null) {
            closeButton.setOnAction(e -> closeWindow());
        }
    }
    
    /**
     * Close the About window.
     */
    private void closeWindow() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}

