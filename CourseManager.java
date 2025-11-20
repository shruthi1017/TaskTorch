package com.tasktorch.controllers;

import com.tasktorch.models.Course;
import com.tasktorch.models.TaskManager;
import java.util.List;

/**
 * Helper class to manage courses (used by TaskController).
 */
public class CourseManager {
    private TaskManager taskManager;

    public CourseManager() {
        this.taskManager = new TaskManager();
    }

    /**
     * Load courses.
     * 
     * @return List of Course objects
     */
    public List<Course> loadCourses() {
        return taskManager.loadCourses();
    }

    /**
     * Save courses.
     * 
     * @param courses List of Course objects to save
     */
    public void saveCourses(List<Course> courses) {
        taskManager.saveCourses(courses);
    }
}

