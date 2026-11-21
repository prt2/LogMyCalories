// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.webappserver.model;

import java.time.LocalDate;

/**
 * Represents a single workout log item.
 */
public abstract class WorkoutLog implements Comparable<WorkoutLog> {

    private String name;
    private LocalDate date;
    private String description;
    private int caloriesBurned;

    /**
     * Creates a workout log with validated information.
     *
     * @param name           the name of the workout
     * @param date           the workout date
     * @param description    the workout description
     * @param caloriesBurned calories burned during the workout
     * @throws IllegalArgumentException if any required value is invalid
     */
    public WorkoutLog(String name, LocalDate date,
            String description, int caloriesBurned) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Workout name cannot be empty.");
        }

        if (name.contains("\n") || name.contains("\r")) {
            throw new IllegalArgumentException(
                    "Workout name must be a single line.");
        }

        if (date == null || date.getYear() < 1900) {
            throw new IllegalArgumentException(
                    "Workout date must be from 1900 onwards.");
        }

        if (description == null) {
            throw new IllegalArgumentException(
                    "Workout description cannot be null.");
        }

        if (description.contains("\n") || description.contains("\r")) {
            throw new IllegalArgumentException(
                    "Workout description must be a single line.");
        }

        if (caloriesBurned < 0) {
            throw new IllegalArgumentException(
                    "Calories burned cannot be negative.");
        }

        this.name = name.trim();
        this.date = date;
        this.description = description;
        this.caloriesBurned = caloriesBurned;
    }

    /**
     * Gets the name of the workout.
     * 
     * @return the name of the workout.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the date of the workout.
     * 
     * @return the date of the workout.
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Gets the description of the workout.
     * 
     * @return the description of the workout.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the calories burned during the workout.
     * 
     * @return the calories burned during the workout.
     */
    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    /**
     * Returns a formatted string containing the details of the workout log item.
     * 
     * @return a string representation of the workout log item.
     */
    @Override
    public String toString() {
        return name
                + "\n- logged on " + date
                + "\n- " + description
                + "\n- burned " + caloriesBurned + " calories";

    }

    /**
     * Compares this workout log item with another based on the date.
     * 
     * @param other the other workout log item to compare to
     * @return a negative integer, zero, or a positive integer as this object's date
     *         is before, equal to, or after the specified object's date.
     */
    @Override
    public int compareTo(WorkoutLog other) {
        return this.date.compareTo(other.date);
    }

}