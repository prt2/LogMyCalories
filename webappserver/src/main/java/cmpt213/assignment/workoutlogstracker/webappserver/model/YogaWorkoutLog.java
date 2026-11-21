// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.webappserver.model;

import java.time.Duration;
import java.time.LocalDate;

/**
 * Represents a yoga workout log with a session duration.
 */
public class YogaWorkoutLog extends WorkoutLog {

    private final Duration duration;

    /**
     * Creates a yoga workout log.
     *
     * @param name           the name of the workout
     * @param date           the date of the workout
     * @param description    the workout description
     * @param caloriesBurned calories burned during the workout
     * @param duration       the duration of the yoga session
     */
    public YogaWorkoutLog(String name, LocalDate date,
            String description, int caloriesBurned,
            Duration duration) {

        super(name, date, description, caloriesBurned);

        if (duration == null || duration.isNegative()) {
            throw new IllegalArgumentException(
                    "Duration cannot be negative or null.");
        }

        this.duration = duration;
    }

    /**
     * Gets the duration of the yoga session.
     *
     * @return the session duration
     */
    public Duration getDuration() {
        return duration;
    }

    /**
     * Returns the formatted information for a yoga workout.
     *
     * @return the yoga workout details
     */
    @Override
    public String toString() {
        return "Workout Log Type: Yoga\n"
                + super.toString()
                + "\n- lasted for " + duration.toHours()
                + " hour(s) " + duration.toMinutesPart()
                + " minute(s) " + duration.toSecondsPart()
                + " second(s)";
    }
}