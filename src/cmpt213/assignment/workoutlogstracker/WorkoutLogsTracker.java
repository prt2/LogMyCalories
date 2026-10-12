// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 1

package cmpt213.assignment.workoutlogstracker;

import java.time.LocalDate;
import java.util.ArrayList;
import java.io.IOException;
import java.io.FileWriter;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Type;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.reflect.TypeToken;

/**
 * Represents the entry point for the workout logs tracker application.
 */
public class WorkoutLogsTracker {

    /**
     * The main method that starts the workout logs tracker application.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        TextMenu menu = new TextMenu("Workout Logs Tracker");
        ArrayList<WorkoutLogItem> workoutItems = loadWorkoutItems();

        while (true) {

            menu.printMenuOptions();

            int choice = menu.readUserInput();

            if (menu.handleUserChoice(choice, workoutItems)) {
                System.out.println("Saving the list to ./list.json...");
                saveWorkoutItems(workoutItems);
                System.out.println();
                System.out.println("Thanks for using " + menu.getTitle() + "!");
                return;
            }
            
        }
    }

    /**
     * Creates a Gson object configured to handle LocalDate values.
     *
     * @return the configured Gson object
     */
    private static Gson createGson() {
        return new GsonBuilder()
            .registerTypeAdapter(LocalDate.class,
                    new TypeAdapter<LocalDate>() {
                        @Override
                        public void write(
                                JsonWriter jsonWriter,
                                LocalDate localDate
                        ) throws IOException {
                            jsonWriter.value(localDate.toString());
                        }

                        @Override
                        public LocalDate read(
                                JsonReader jsonReader
                        ) throws IOException {
                            return LocalDate.parse(
                                    jsonReader.nextString()
                            );
                        }
                    })
            .setPrettyPrinting()
            .create();
    }

    /**
     * Saves the workout items to the JSON file.
     *
     * @param workoutItems the list of workout items to save
     */
    private static void saveWorkoutItems(ArrayList<WorkoutLogItem> workoutItems) {
        Gson gson = createGson();

        try (FileWriter writer = new FileWriter("./list.json")) {
            gson.toJson(workoutItems, writer);
        } catch (IOException e) {
            System.out.println("Error: could not save workout items.");
        }
    }
    
    /**
     * Loads workout items from the JSON file.
     *
     * @return the loaded workout items, or an empty list if the file does not exist
     */
    private static ArrayList<WorkoutLogItem> loadWorkoutItems() {
        File file = new File("./list.json");

        if (!file.exists()) {
            return new ArrayList<>();
        }

        Gson gson = createGson();

        try (FileReader reader = new FileReader(file)) {
            Type workoutListType =
                    new TypeToken<ArrayList<WorkoutLogItem>>() { }.getType();

            ArrayList<WorkoutLogItem> workoutItems =
                    gson.fromJson(reader, workoutListType);

            if (workoutItems == null) {
                return new ArrayList<>();
            }

            return workoutItems;

        } catch (IOException e) {
            System.out.println("Error: could not load workout items.");
            return new ArrayList<>();
        }
    }

}
