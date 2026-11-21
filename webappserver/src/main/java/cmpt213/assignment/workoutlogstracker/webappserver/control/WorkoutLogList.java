
package cmpt213.assignment.workoutlogstracker.webappserver.control;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import cmpt213.assignment.workoutlogstracker.webappserver.model.WorkoutLog;

/**
 * Manages the collection of workout logs stored on the server.
 */
public class WorkoutLogList {

    private final ArrayList<WorkoutLog> workouts;

    /**
     * Creates an empty workout log list.
     */
    public WorkoutLogList() {
        workouts = new ArrayList<>();
    }

    /**
     * Adds a workout log to the collection.
     *
     * @param workout the workout to add
     */
    public void addWorkout(WorkoutLog workout) {
        workouts.add(workout);
    }

    /**
     * Removes a workout log from the collection.
     *
     * @param workout the workout to remove
     */
    public void removeWorkout(WorkoutLog workout) {
        workouts.remove(workout);
    }

    /**
     * Returns workouts sorted by date, oldest first.
     *
     * @return the sorted workout list
     */
    public List<WorkoutLog> getWorkoutsByDate() {
        return workouts.stream()
                .sorted()
                .toList();
    }

    /**
     * Returns workouts sorted by calories burned.
     *
     * @return the sorted workout list
     */
    public List<WorkoutLog> getWorkoutsByCalories() {
        return workouts.stream()
                .sorted(Comparator.comparingInt(
                        WorkoutLog::getCaloriesBurned))
                .toList();
    }

    /**
     * Returns the number of workout logs.
     *
     * @return number of workouts
     */
    public int size() {
        return workouts.size();
    }
}
