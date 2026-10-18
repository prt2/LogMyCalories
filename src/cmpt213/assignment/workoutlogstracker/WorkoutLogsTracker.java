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
        TextMenu menu = new TextMenu("Workout Logs Tracker", workoutItems);

        if (!workoutItems.loadWorkoutItems()) {
            menu.showLoadError();
            return;
        }

        while (true) {
            menu.printMenuOptions();

            int choice = menu.readUserInput();

            if (menu.handleUserChoice(choice)) {
                menu.showSavingMessage();

                if (!workoutItems.saveWorkoutItems()) {
                    menu.showSaveError();
                }

                menu.showGoodbye();
                return;
            }
        }
    }
}
