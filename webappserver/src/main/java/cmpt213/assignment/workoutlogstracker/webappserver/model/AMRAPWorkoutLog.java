// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.webappserver.model;

import java.time.LocalDate;

/**
 * Represents an AMRAP workout log with a repetition count.
 */
public class AMRAPWorkoutLog extends WorkoutLog {

    private final int reps;

    /**
     * Creates an AMRAP workout log.
     *
     * @param name           the name of the workout
     * @param date           the date of the workout
     * @param description    the workout description
     * @param caloriesBurned calories burned during the workout
     * @param reps           number of repetitions, must be non-negative
     */
    public AMRAPWorkoutLog(String name, LocalDate date,
            String description, int caloriesBurned,
            int reps) {

        super(name, date, description, caloriesBurned);

        if (reps < 0) {
            throw new IllegalArgumentException(
                    "Number of reps cannot be negative.");
        }

        this.reps = reps;
    }

    /**
     * Gets the number of repetitions.
     *
     * @return the number of repetitions
     */
    public int getReps() {
        return reps;
    }

    /**
     * Returns the formatted information for an AMRAP workout.
     *
     * @return the AMRAP workout details
     */
    @Override
    public String toString() {
        return "Workout Log Type: AMRAP\n"
                + super.toString()
                + "\n- " + reps + " reps";
    }
}