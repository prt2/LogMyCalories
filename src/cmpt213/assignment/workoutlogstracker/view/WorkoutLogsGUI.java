
package cmpt213.assignment.workoutlogstracker.view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import cmpt213.assignment.workoutlogstracker.control.WorkoutLogList;

/**
 * Represents the graphical user interface for the
 * Workout Logs Tracker application.
 */
public class WorkoutLogsGUI extends JFrame {

    private final WorkoutLogList workoutList;

    /**
     * Creates and initializes the main application window.
     */
    public WorkoutLogsGUI() {
        workoutList = new WorkoutLogList();

        setTitle("Workout Logs Tracker");
        setSize(650, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel welcomeLabel = new JLabel(
                "Welcome to Workout Logs Tracker!",
                SwingConstants.CENTER);

        add(welcomeLabel);

        setVisible(true);
    }
}
