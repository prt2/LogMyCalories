// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.webappserver.model;

import java.time.LocalDate;
import java.time.Duration;

/**
 * Factory responsible for creating different workout log types.
 */
public class WorkoutLogFactory {

        /**
         * Creates an AMRAP workout log.
         *
         * @param name           the workout name
         * @param date           the workout date
         * @param description    the workout description
         * @param caloriesBurned calories burned
         * @param reps           number of repetitions
         * @return a new AMRAP workout log
         */
        public static WorkoutLog getInstance(
                        String name, LocalDate date,
                        String description, int caloriesBurned, int reps) {

                return new AMRAPWorkoutLog(
                                name, date, description, caloriesBurned, reps);
        }

        /**
         * Creates a named workout log.
         *
         * @param name           the workout name
         * @param date           the workout date
         * @param description    the workout description
         * @param caloriesBurned calories burned
         * @param knownName      the known name of the workout
         * @return a new named workout log
         */
        public static WorkoutLog getInstance(
                        String name, LocalDate date,
                        String description, int caloriesBurned, String knownName) {

                return new NamedWorkoutLog(
                                name, date, description, caloriesBurned, knownName);
        }

        /**
         * Creates a yoga workout log.
         *
         * @param name           the workout name
         * @param date           the workout date
         * @param description    the workout description
         * @param caloriesBurned calories burned
         * @param duration       the yoga session duration
         * @return a new yoga workout log
         */
        public static WorkoutLog getInstance(
                        String name, LocalDate date,
                        String description, int caloriesBurned, Duration duration) {

                return new YogaWorkoutLog(
                                name, date, description, caloriesBurned, duration);
        }
}