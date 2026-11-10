// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 3

package cmpt213.assignment.workoutlogstracker;

import javax.swing.SwingUtilities;

import cmpt213.assignment.workoutlogstracker.view.WorkoutLogsGUI;

/**
 * Entry point for the Workout Logs Tracker application.
 */
public class WorkoutLogsTracker {

    /**
     * Starts the graphical user interface.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WorkoutLogsGUI());
    }
}
