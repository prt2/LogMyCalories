// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.webappserver.model;

import java.time.LocalDate;

/**
 * Represents a named workout log with a known workout name.
 */
public class NamedWorkoutLog extends WorkoutLog {

    private final String knownName;

    /**
     * Creates a named workout log.
     *
     * @param name           the name of the workout
     * @param date           the workout date
     * @param description    the workout description
     * @param caloriesBurned calories burned during the workout
     * @param knownName      the known name of the workout
     */
    public NamedWorkoutLog(String name, LocalDate date,
            String description, int caloriesBurned,
            String knownName) {

        super(name, date, description, caloriesBurned);

        if (knownName == null || knownName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Known name cannot be empty.");
        }

        if (knownName.contains("\n") || knownName.contains("\r")) {
            throw new IllegalArgumentException(
                    "Known name must be a single line.");
        }

        this.knownName = knownName;
    }

    /**
     * Gets the known name of the workout.
     *
     * @return the known workout name
     */
    public String getKnownName() {
        return knownName;
    }

    /**
     * Returns the formatted information for a named workout.
     *
     * @return the named workout details
     */
    @Override
    public String toString() {
        return "Workout Log Type: Named\n"
                + super.toString()
                + "\n- known as " + knownName;
    }
}