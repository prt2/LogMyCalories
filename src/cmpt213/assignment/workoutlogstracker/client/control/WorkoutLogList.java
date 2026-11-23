// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.client.control;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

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

import cmpt213.assignment.workoutlogstracker.client.gson.extras.RuntimeTypeAdapterFactory;

import cmpt213.assignment.workoutlogstracker.client.model.WorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.AMRAPWorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.NamedWorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.YogaWorkoutLog;

/**
 * Manages a collection of workout logs and provides
 * operations for accessing and analyzing them.
 */
public class WorkoutLogList {

    private final ArrayList<WorkoutLog> workouts;
    private final WorkoutServerClient serverClient = new WorkoutServerClient();

    /**
     * Creates an empty workout log list.
     */
    public WorkoutLogList() {
        workouts = new ArrayList<>();
    }

    /**
     * Sends a workout to the server and updates the local list.
     *
     * @param workout the workout to add
     * @throws IllegalStateException if the server request fails
     */
    public void addWorkout(WorkoutLog workout) {

        String endpoint;

        if (workout instanceof AMRAPWorkoutLog) {
            endpoint = "/addWorkoutLog/amrap";
        } else if (workout instanceof NamedWorkoutLog) {
            endpoint = "/addWorkoutLog/named";
        } else if (workout instanceof YogaWorkoutLog) {
            endpoint = "/addWorkoutLog/yoga";
        } else {
            throw new IllegalArgumentException(
                    "Unsupported workout type.");
        }

        Gson gson = createGson();
        String json = gson.toJson(workout, WorkoutLog.class);

        try {
            String response = serverClient.post(endpoint, json);
            updateWorkoutsFromJson(response);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Workout request was interrupted.", e);
        } catch (IOException | JsonParseException | DateTimeException e) {
            throw new IllegalStateException(
                    "Could not add workout to the server: "
                            + e.getMessage(),
                    e);
        }
    }

    /**
     * Removes the selected workout through the server.
     * Distinguishes identical workouts by their occurrence
     * in chronological order.
     *
     * @param workout the workout selected for removal
     * @throws IllegalStateException if removal fails
     */
    public void removeWorkout(WorkoutLog workout) {

        // Determine which occurrence was selected in the GUI.
        int occurrence = 0;
        boolean found = false;

        for (WorkoutLog current : getWorkoutsByDate()) {

            if (current == workout) {
                found = true;
                break;
            }

            if (sameWorkoutDetails(current, workout)) {
                occurrence++;
            }
        }

        if (!found) {
            throw new IllegalStateException(
                    "Selected workout is no longer available.");
        }

        try {
            Gson gson = createGson();

            String json = serverClient.get("/listAll");

            Type listType = new TypeToken<List<WorkoutLog>>() {
            }.getType();

            List<WorkoutLog> allWorkouts = gson.fromJson(json, listType);

            if (allWorkouts == null) {
                throw new IllegalStateException(
                        "Invalid workout list received from server.");
            }

            // Find the corresponding occurrence in the full server list.
            int index = -1;
            int matches = 0;

            for (int i = 0; i < allWorkouts.size(); i++) {

                WorkoutLog current = allWorkouts.get(i);

                if (sameWorkoutDetails(current, workout)) {

                    if (matches == occurrence) {
                        index = i;
                        break;
                    }

                    matches++;
                }
            }

            if (index < 0) {
                throw new IllegalStateException(
                        "Workout not found on the server.");
            }

            String requestJson = gson.toJson(
                    java.util.Map.of("index", index));

            String response = serverClient.post(
                    "/removeWorkoutLog", requestJson);

            updateWorkoutsFromJson(response);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Workout removal was interrupted.", e);

        } catch (IOException | JsonParseException
                | DateTimeException e) {
            throw new IllegalStateException(
                    "Could not remove workout from the server: "
                            + e.getMessage(),
                    e);
        }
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
     * Returns all workout logs sorted by date, oldest first.
     *
     * @return the workouts sorted chronologically
     */
    public List<WorkoutLog> getWorkoutsByDate() {
        return workouts.stream()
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
        RuntimeTypeAdapterFactory<WorkoutLog> typeAdapter = RuntimeTypeAdapterFactory
                .of(WorkoutLog.class, "type")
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
     * Requests the server to save the workout logs.
     *
     * @return true if the server saved successfully,
     *         false otherwise
     */
    public boolean saveWorkoutItems() {

        try {
            serverClient.get("/exit");
            return true;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Loads all workout logs from the web server.
     *
     * @return true if loading succeeds, false otherwise
     */
    public boolean loadWorkoutItems() {

        try {
            refreshFromServer("/listAll");
            return true;

        } catch (IllegalStateException e) {
            return false;
        }
    }

    /**
     * Updates the local workout list using a JSON response
     * received from the web server.
     *
     * @param json the JSON representation of the workout list
     */
    private void updateWorkoutsFromJson(String json) {

        Gson gson = createGson();

        Type workoutListType = new TypeToken<ArrayList<WorkoutLog>>() {
        }.getType();

        ArrayList<WorkoutLog> updatedWorkouts = gson.fromJson(json, workoutListType);

        if (updatedWorkouts == null) {
            throw new IllegalStateException(
                    "Invalid workout list received from server.");
        }

        workouts.clear();
        workouts.addAll(updatedWorkouts);
    }

    /**
     * Retrieves workout logs from the specified server endpoint
     * and updates the local workout collection.
     *
     * @param endpoint the REST endpoint to request
     * @throws IllegalStateException if the request or parsing fails
     */
    public void refreshFromServer(String endpoint) {

        try {
            String json = serverClient.get(endpoint);
            updateWorkoutsFromJson(json);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Server request was interrupted.", e);
        } catch (IOException | JsonParseException
                | DateTimeException e) {
            throw new IllegalStateException(
                    "Could not retrieve workouts from the server: "
                            + e.getMessage(),
                    e);
        }
    }

    /**
     * Checks whether two workouts have identical information.
     *
     * @param first  the first workout
     * @param second the second workout
     * @return true if their types and details match
     */
    private boolean sameWorkoutDetails(WorkoutLog first, WorkoutLog second) {
        return first.getClass() == second.getClass()
                && first.toString().equals(second.toString());
    }

}