// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 2

package cmpt213.assignment.workoutlogstracker;

import cmpt213.assignment.workoutlogstracker.model.WorkoutLogList;
import cmpt213.assignment.workoutlogstracker.textui.TextMenu;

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

        WorkoutLogList workoutItems = new WorkoutLogList();

        if (!workoutItems.loadWorkoutItems()) {
            System.out.println("Error: could not load workout items.");
            System.out.println("Exiting to prevent overwriting saved data.");
            return;
        }

        TextMenu menu = new TextMenu("Workout Logs Tracker", workoutItems);

        while (true) {

            menu.printMenuOptions();

            int choice = menu.readUserInput();

            if (menu.handleUserChoice(choice)) {
                System.out.println("Saving the list to ./list.json...");

                if (!workoutItems.saveWorkoutItems()) {
                    System.out.println("Error: could not save workout items.");
                }

                System.out.println();
                System.out.println("Thanks for using " + menu.getTitle() + "!");
                return;
            }
        }
    }
}
