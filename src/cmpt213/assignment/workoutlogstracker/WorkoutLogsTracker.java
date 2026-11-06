// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 3

package cmpt213.assignment.workoutlogstracker;

import cmpt213.assignment.workoutlogstracker.control.WorkoutLogList;
import cmpt213.assignment.workoutlogstracker.textui.TextMenu;

/**
 * Entry point for the Workout Logs Tracker application.
 */
public class WorkoutLogsTracker {

    /**
     * Starts the workout tracker application.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        WorkoutLogList workoutItems = new WorkoutLogList();
        TextMenu menu = new TextMenu(
                "Workout Logs Tracker", workoutItems);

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
