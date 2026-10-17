// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 2

package cmpt213.assignment.workoutlogstracker.model;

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
     * Constructor to initialize the workout log item with given details.
     *
     * @param name           the name of the workout, cannot be empty
     * @param date           the date of the workout
     * @param description    the description of the workout
     * @param caloriesBurned the number of calories burned during the workout
     */
    public WorkoutLog(String name, LocalDate date, String description, int caloriesBurned) {
        this.name = name;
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