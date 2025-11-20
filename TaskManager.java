package com.tasktorch.models;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles saving and loading data from CSV files.
 */
public class TaskManager {
    private static final String TASKS_FILE = "data/tasks.csv";
    private static final String CLASSES_FILE = "data/classes.csv";
    private static final String SETTINGS_FILE = "data/settings.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * Load tasks from CSV file.
     * 
     * @return List of Task objects
     */
    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();
        
        try {
            // Create data directory if it doesn't exist
            Files.createDirectories(Paths.get("data"));
            
            File file = new File(TASKS_FILE);
            if (!file.exists()) {
                return tasks; // Return empty list if file doesn't exist
            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String header = br.readLine(); // Skip header
                if (header == null) {
                    return tasks;
                }

                String line;
                while ((line = br.readLine()) != null) {
                    String[] values = parseCSVLine(line);
                    if (values.length >= 6) {
                        Task task = new Task(
                            values[0], // taskId
                            values[1], // title
                            LocalDate.parse(values[2], DATE_FORMATTER), // dueDate
                            values[3], // className
                            values.length > 4 ? values[4] : "", // notes
                            Status.fromString(values.length > 5 ? values[5] : "pending"), // status
                            Priority.fromString(values.length > 6 ? values[6] : "medium") // priority
                        );
                        tasks.add(task);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
        }
        
        return tasks;
    }

    /**
     * Save tasks to CSV file.
     * 
     * @param tasks List of Task objects to save
     */
    public void saveTasks(List<Task> tasks) {
        try {
            // Create data directory if it doesn't exist
            Files.createDirectories(Paths.get("data"));

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(TASKS_FILE))) {
                // Write header
                bw.write("taskId,title,dueDate,className,notes,status,priority\n");

                // Write tasks
                for (Task task : tasks) {
                    bw.write(escapeCSV(task.getTaskId()) + ",");
                    bw.write(escapeCSV(task.getTitle()) + ",");
                    bw.write(task.getDueDate().format(DATE_FORMATTER) + ",");
                    bw.write(escapeCSV(task.getClassName()) + ",");
                    bw.write(escapeCSV(task.getNotes()) + ",");
                    bw.write(task.getStatus().getValue() + ",");
                    bw.write(task.getPriority().getValue() + "\n");
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }

    /**
     * Load courses from CSV file.
     * 
     * @return List of Course objects
     */
    public List<Course> loadCourses() {
        List<Course> courses = new ArrayList<>();
        
        try {
            // Create data directory if it doesn't exist
            Files.createDirectories(Paths.get("data"));
            
            File file = new File(CLASSES_FILE);
            if (!file.exists()) {
                return courses; // Return empty list if file doesn't exist
            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String header = br.readLine(); // Skip header
                if (header == null) {
                    return courses;
                }

                String line;
                while ((line = br.readLine()) != null) {
                    String[] values = parseCSVLine(line);
                    if (values.length >= 2) {
                        Course course = new Course(
                            values[0], // courseId
                            values[1], // name
                            values.length > 2 ? values[2] : "#000000", // colorHex
                            values.length > 3 ? values[3] : "" // professor
                        );
                        courses.add(course);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading courses: " + e.getMessage());
        }
        
        return courses;
    }

    /**
     * Save courses to CSV file.
     * 
     * @param courses List of Course objects to save
     */
    public void saveCourses(List<Course> courses) {
        try {
            // Create data directory if it doesn't exist
            Files.createDirectories(Paths.get("data"));

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(CLASSES_FILE))) {
                // Write header
                bw.write("courseId,name,colorHex,professor\n");

                // Write courses
                for (Course course : courses) {
                    bw.write(escapeCSV(course.getCourseId()) + ",");
                    bw.write(escapeCSV(course.getName()) + ",");
                    bw.write(course.getColorHex() + ",");
                    bw.write(escapeCSV(course.getProfessor()) + "\n");
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving courses: " + e.getMessage());
        }
    }

    /**
     * Get tasks for the current week.
     * 
     * @return List of tasks due within the next 7 days
     */
    public List<Task> getTasksForWeek() {
        List<Task> allTasks = loadTasks();
        List<Task> weekTasks = new ArrayList<>();
        LocalDate today = LocalDate.now();
        LocalDate weekFromNow = today.plusDays(7);

        for (Task task : allTasks) {
            LocalDate dueDate = task.getDueDate();
            if ((dueDate.isEqual(today) || dueDate.isAfter(today)) && 
                (dueDate.isBefore(weekFromNow) || dueDate.isEqual(weekFromNow))) {
                weekTasks.add(task);
            }
        }

        return weekTasks;
    }

    /**
     * Load user settings from text file.
     * 
     * @return UserSettings object
     */
    public UserSettings loadSettings() {
        UserSettings settings = new UserSettings();
        
        try {
            // Create data directory if it doesn't exist
            Files.createDirectories(Paths.get("data"));
            
            File file = new File(SETTINGS_FILE);
            if (!file.exists()) {
                return settings; // Return default settings if file doesn't exist
            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split("=", 2);
                    if (parts.length == 2) {
                        String key = parts[0].trim();
                        String value = parts[1].trim();
                        
                        switch (key) {
                            case "theme":
                                settings.setTheme(Theme.fromString(value));
                                break;
                            case "dailyReminder":
                                settings.setDailyReminder(Boolean.parseBoolean(value));
                                break;
                            case "remindDaysBeforeDue":
                                settings.setRemindDaysBeforeDue(Integer.parseInt(value));
                                break;
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading settings: " + e.getMessage());
        }
        
        return settings;
    }

    /**
     * Save user settings to text file.
     * 
     * @param settings UserSettings object to save
     */
    public void saveSettings(UserSettings settings) {
        try {
            // Create data directory if it doesn't exist
            Files.createDirectories(Paths.get("data"));

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(SETTINGS_FILE))) {
                bw.write("theme=" + settings.getTheme().getValue() + "\n");
                bw.write("dailyReminder=" + settings.isDailyReminder() + "\n");
                bw.write("remindDaysBeforeDue=" + settings.getRemindDaysBeforeDue() + "\n");
            }
        } catch (IOException e) {
            System.err.println("Error saving settings: " + e.getMessage());
        }
    }

    // Helper methods for CSV parsing
    private String[] parseCSVLine(String line) {
        List<String> values = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder current = new StringBuilder();

        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                values.add(current.toString());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        values.add(current.toString());
        
        return values.toArray(new String[0]);
    }

    private String escapeCSV(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}

