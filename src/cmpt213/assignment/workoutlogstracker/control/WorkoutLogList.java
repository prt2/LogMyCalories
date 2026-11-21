// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.control;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.lang.reflect.Type;
import java.time.DateTimeException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import cmpt213.assignment.workoutlogstracker.gson.extras.RuntimeTypeAdapterFactory;

import cmpt213.assignment.workoutlogstracker.model.WorkoutLog;
import cmpt213.assignment.workoutlogstracker.model.AMRAPWorkoutLog;
import cmpt213.assignment.workoutlogstracker.model.NamedWorkoutLog;
import cmpt213.assignment.workoutlogstracker.model.YogaWorkoutLog;

/**
 * Manages a collection of workout logs and provides
 * operations for accessing and analyzing them.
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
     * Removes a workout by its index in chronological order.
     *
     * @param index the zero-based index of the workout
     * @return the removed workout
     */
    public WorkoutLog removeWorkout(int index) {
        List<WorkoutLog> sorted = getWorkoutsByDate();
        WorkoutLog removed = sorted.get(index);
        workouts.remove(removed);
        return removed;
    }

    /**
     * Removes the specified workout from the collection.
     *
     * @param workout the workout to remove
     */
    public void removeWorkout(WorkoutLog workout) {
        workouts.remove(workout);
    }

    /**
     * Returns workouts sorted by date, oldest first.
     *
     * @return a chronologically sorted list
     */
    public List<WorkoutLog> getWorkoutsByDate() {
        return workouts.stream()
                .sorted()
                .toList();
    }

    /**
     * Returns workouts sorted by calories burned in ascending order.
     *
     * @return a list of workouts sorted by calories burned
     */
    public List<WorkoutLog> getWorkoutsByCalories() {
        return workouts.stream()
                .sorted(Comparator.comparingInt(
                        WorkoutLog::getCaloriesBurned))
                .toList();
    }

    /**
     * Returns workouts of a specified type, sorted by date.
     *
     * @param type the workout subclass to filter by
     * @return matching workouts in chronological order
     */
    public List<WorkoutLog> getWorkoutsByType(
            Class<? extends WorkoutLog> type) {

        return workouts.stream()
                .filter(type::isInstance)
                .sorted()
                .toList();
    }

    /**
     * Calculates the total calories burned across all workouts.
     *
     * @return total calories burned
     */
    public int getTotalCalories() {
        return workouts.stream()
                .mapToInt(WorkoutLog::getCaloriesBurned)
                .sum();
    }

    /**
     * Finds the workout with the lowest calories burned.
     *
     * @return the lowest-calorie workout, or null if empty
     */
    public WorkoutLog getLowestCaloriesWorkout() {
        return workouts.stream()
                .min(Comparator.comparingInt(WorkoutLog::getCaloriesBurned))
                .orElse(null);
    }

    /**
     * Finds the workout with the highest calories burned.
     *
     * @return the highest-calorie workout, or null if empty
     */
    public WorkoutLog getHighestCaloriesWorkout() {
        return workouts.stream()
                .max(Comparator.comparingInt(WorkoutLog::getCaloriesBurned))
                .orElse(null);
    }

    /**
     * Checks whether the collection is empty.
     *
     * @return true if there are no workouts
     */
    public boolean isEmpty() {
        return workouts.isEmpty();
    }

    /**
     * Returns the number of stored workouts.
     *
     * @return the number of workouts
     */
    public int size() {
        return workouts.size();
    }

    /**
     * Creates a Gson object configured to handle workout log types,
     * LocalDate values, and Duration values.
     *
     * @return the configured Gson object
     */
    private Gson createGson() {
        RuntimeTypeAdapterFactory<WorkoutLog> typeAdapter = RuntimeTypeAdapterFactory.of(WorkoutLog.class, "type")
                .registerSubtype(AMRAPWorkoutLog.class, "AMRAP")
                .registerSubtype(NamedWorkoutLog.class, "Named")
                .registerSubtype(YogaWorkoutLog.class, "Yoga");

        return new GsonBuilder()
                .registerTypeAdapterFactory(typeAdapter)
                .registerTypeAdapter(LocalDate.class,
                        new TypeAdapter<LocalDate>() {
                            @Override
                            public void write(JsonWriter writer, LocalDate date)
                                    throws IOException {
                                writer.value(date.toString());
                            }

                            @Override
                            public LocalDate read(JsonReader reader)
                                    throws IOException {
                                return LocalDate.parse(reader.nextString());
                            }
                        })
                .registerTypeAdapter(Duration.class,
                        new TypeAdapter<Duration>() {
                            @Override
                            public void write(JsonWriter writer, Duration duration)
                                    throws IOException {
                                writer.value(duration.getSeconds());
                            }

                            @Override
                            public Duration read(JsonReader reader)
                                    throws IOException {
                                return Duration.ofSeconds(reader.nextLong());
                            }
                        })
                .setPrettyPrinting()
                .create();
    }

    /**
     * Saves the workout items to the JSON file.
     *
     * @return true if the list was saved successfully
     */
    public boolean saveWorkoutItems() {
        Gson gson = createGson();

        Type workoutListType = new TypeToken<ArrayList<WorkoutLog>>() {
        }.getType();

        try (FileWriter writer = new FileWriter("./list.json")) {
            gson.toJson(workouts, workoutListType, writer);
            return true;
        } catch (IOException | JsonParseException e) {
            return false;
        }
    }

    /**
     * Loads workout items from the JSON file.
     *
     * @return true if the list was loaded successfully or
     *         the file does not exist, false otherwise
     */
    public boolean loadWorkoutItems() {
        File file = new File("./list.json");

        if (!file.exists()) {
            return true;
        }

        Gson gson = createGson();

        Type workoutListType = new TypeToken<ArrayList<WorkoutLog>>() {
        }.getType();

        try (FileReader reader = new FileReader(file)) {
            ArrayList<WorkoutLog> loadedItems = gson.fromJson(reader, workoutListType);

            workouts.clear();

            if (loadedItems != null) {
                workouts.addAll(loadedItems);
            }

            return true;
        } catch (IOException | JsonParseException | DateTimeException e) {
            return false;
        }
    }

}