package com.tasktorch.models;

/**
 * Represents a course/class.
 */
public class Course {
    private String courseId;
    private String name;
    private String colorHex;
    private String professor;

    /**
     * Constructor for Course.
     * 
     * @param courseId Unique identifier for the course
     * @param name Name of the course
     * @param colorHex Hexadecimal color code for the course
     * @param professor Name of the professor
     */
    public Course(String courseId, String name, String colorHex, String professor) {
        this.courseId = courseId;
        this.name = name;
        this.colorHex = colorHex != null ? colorHex : "#000000";
        this.professor = professor != null ? professor : "";
    }

    /**
     * Get the display name of the course.
     * 
     * @return Formatted display name with professor if available
     */
    public String getDisplayName() {
        if (professor != null && !professor.isEmpty()) {
            return name + " - " + professor;
        }
        return name;
    }

    /**
     * Get the color hex code for the course.
     * 
     * @return Hexadecimal color code
     */
    public String getColor() {
        return colorHex;
    }

    // Getters and Setters
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColorHex() {
        return colorHex;
    }

    public void setColorHex(String colorHex) {
        this.colorHex = colorHex;
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }
}

