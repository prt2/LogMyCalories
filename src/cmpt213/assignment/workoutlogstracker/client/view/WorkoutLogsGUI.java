// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.client.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import cmpt213.assignment.workoutlogstracker.client.control.WorkoutLogList;

import java.awt.Component;
import java.awt.Dimension;
import java.util.List;

import javax.swing.Box;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

import cmpt213.assignment.workoutlogstracker.client.model.WorkoutLog;

import cmpt213.assignment.workoutlogstracker.client.model.AMRAPWorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.NamedWorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.YogaWorkoutLog;

import java.util.stream.IntStream;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import java.awt.Container;
import java.awt.Cursor;
import java.util.concurrent.ExecutionException;
import javax.swing.SwingWorker;

/**
 * Represents the graphical user interface for the
 * Workout Logs Tracker application.
 */
public class WorkoutLogsGUI extends JFrame {

    private final WorkoutLogList workoutList;

    private JPanel workoutPanel;

    private JButton allButton;
    private JButton caloriesButton;
    private JButton summaryButton;
    private JButton amrapButton;
    private JButton namedButton;
    private JButton yogaButton;
    private JButton addButton;

    private boolean busy = false;

    /**
     * Creates and initializes the main application window.
     */
    public WorkoutLogsGUI() {

        workoutList = new WorkoutLogList();

        setTitle("Workout Logs Tracker");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        createNavigationPanel();
        createWorkoutPanel();
        createBottomPanel();

        registerWindowListener();

        setVisible(true);

        showAllWorkouts();
    }

    /**
     * Creates the navigation and workout type filter buttons.
     */
    private void createNavigationPanel() {
        JPanel navigationPanel = new JPanel();

        navigationPanel.setLayout(
                new BoxLayout(navigationPanel, BoxLayout.Y_AXIS));

        JPanel operationPanel = new JPanel(new FlowLayout());

        allButton = new JButton("All");
        allButton.addActionListener(e -> showAllWorkouts());

        caloriesButton = new JButton("By Calories");
        summaryButton = new JButton("Calories Summary");

        operationPanel.add(allButton);

        operationPanel.add(caloriesButton);
        caloriesButton.addActionListener(e -> showWorkoutsByCalories());

        operationPanel.add(summaryButton);
        summaryButton.addActionListener(e -> showCaloriesSummary());

        JPanel filterPanel = new JPanel(new FlowLayout());

        amrapButton = new JButton("AMRAP");
        namedButton = new JButton("Named");
        yogaButton = new JButton("Yoga");

        filterPanel.add(new JLabel("Filter by type:"));
        filterPanel.add(amrapButton);
        amrapButton.addActionListener(e -> showWorkoutsByType(AMRAPWorkoutLog.class));

        filterPanel.add(namedButton);
        namedButton.addActionListener(e -> showWorkoutsByType(NamedWorkoutLog.class));

        filterPanel.add(yogaButton);
        yogaButton.addActionListener(e -> showWorkoutsByType(YogaWorkoutLog.class));

        navigationPanel.add(operationPanel);
        navigationPanel.add(filterPanel);

        add(navigationPanel, BorderLayout.NORTH);
    }

    /**
     * Creates the scrollable area for displaying workout logs.
     */
    private void createWorkoutPanel() {
        workoutPanel = new JPanel();

        workoutPanel.setLayout(
                new BoxLayout(workoutPanel, BoxLayout.Y_AXIS));

        workoutPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(workoutPanel);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Creates the bottom panel containing the Add Workout button.
     */
    private void createBottomPanel() {

        JPanel bottomPanel = new JPanel(new FlowLayout());

        addButton = new JButton("Add Workout");

        addButton.addActionListener(e -> openAddWorkoutDialog());

        bottomPanel.add(addButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Creates a panel displaying the details of a workout.
     *
     * @param workout the workout to display
     * @param title   the title of the workout panel
     * @return the panel containing the workout details
     */
    private JPanel createWorkoutCard(
            WorkoutLog workout, String title) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBorder(BorderFactory.createTitledBorder(title));

        JTextArea details = new JTextArea(workout.toString());
        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setOpaque(false);

        details.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10));

        card.add(details, BorderLayout.CENTER);

        JButton removeButton = new JButton("Remove");

        removeButton.addActionListener(e -> removeWorkout(workout));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        buttonPanel.add(removeButton);

        card.add(buttonPanel, BorderLayout.SOUTH);

        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 220));

        return card;
    }

    /**
     * Displays the given workout logs in the scrollable panel.
     *
     * @param workouts the workouts to display
     */
    private void displayWorkouts(List<WorkoutLog> workouts) {

        workoutPanel.removeAll();

        if (workouts.isEmpty()) {
            JLabel emptyLabel = new JLabel("No items to show.");
            emptyLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            workoutPanel.add(emptyLabel);
        } else {
            IntStream.range(0, workouts.size())
                    .forEach(i -> {
                        JPanel card = createWorkoutCard(
                                workouts.get(i), "Workout Log #" + (i + 1));

                        workoutPanel.add(card);
                        workoutPanel.add(Box.createVerticalStrut(10));
                    });
        }

        workoutPanel.revalidate();
        workoutPanel.repaint();
    }

    /**
     * Displays all workout logs in chronological order.
     */
    private void showAllWorkouts() {

        runServerTask(
                () -> workoutList.refreshFromServer("/listAll"),
                () -> displayWorkouts(workoutList.getWorkoutsByDate()));
    }

    /**
     * Displays workouts of the specified type.
     *
     * @param type the workout subclass to display
     */
    private void showWorkoutsByType(
            Class<? extends WorkoutLog> type) {

        String endpoint;

        if (type == AMRAPWorkoutLog.class) {
            endpoint = "/listAllItemsOfAMRAP";
        } else if (type == NamedWorkoutLog.class) {
            endpoint = "/listAllItemsOfNamed";
        } else if (type == YogaWorkoutLog.class) {
            endpoint = "/listAllItemsOfYoga";
        } else {
            throw new IllegalArgumentException(
                    "Unsupported workout type.");
        }

        runServerTask(
                () -> workoutList.refreshFromServer(endpoint),
                () -> displayWorkouts(workoutList.getWorkoutsByType(type)));
    }

    /**
     * Displays workouts sorted by calories burned.
     */
    private void showWorkoutsByCalories() {

        runServerTask(
                () -> workoutList.refreshFromServer(
                        "/listItemsByCaloriesBurned"),
                () -> displayWorkouts(workoutList.getWorkoutsByCalories()));
    }

    /**
     * Retrieves the workouts and displays the calorie summary.
     */
    private void showCaloriesSummary() {

        runServerTask(
                () -> workoutList.refreshFromServer("/showCaloriesSummary"),
                this::displayCaloriesSummary);
    }

    /**
     * Displays total calories and the lowest- and highest-calorie workouts.
     */
    private void displayCaloriesSummary() {

        if (workoutList.isEmpty()) {
            displayWorkouts(List.of());
            return;
        }

        workoutPanel.removeAll();

        JLabel totalLabel = new JLabel(
                "Total Calories Burned: "
                        + workoutList.getTotalCalories());

        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        workoutPanel.add(totalLabel);
        workoutPanel.add(Box.createVerticalStrut(15));

        WorkoutLog lowest = workoutList.getLowestCaloriesWorkout();
        WorkoutLog highest = workoutList.getHighestCaloriesWorkout();

        workoutPanel.add(createWorkoutCard(
                lowest, "Lowest Calories Workout"));

        workoutPanel.add(Box.createVerticalStrut(10));

        workoutPanel.add(createWorkoutCard(
                highest, "Highest Calories Workout"));

        workoutPanel.revalidate();
        workoutPanel.repaint();
    }

    /**
     * Opens the dialog and sends the created workout
     * to the server in the background.
     */
    private void openAddWorkoutDialog() {

        AddWorkoutDialog dialog = new AddWorkoutDialog(this);
        dialog.setVisible(true);

        WorkoutLog workout = dialog.getCreatedWorkout();

        if (workout != null) {
            runServerTask(
                    () -> workoutList.addWorkout(workout),
                    () -> displayWorkouts(workoutList.getWorkoutsByDate()));
        }
    }

    /**
     * Requests confirmation before removing a workout
     * from the server.
     *
     * @param workout the workout to remove
     */
    private void removeWorkout(WorkoutLog workout) {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to remove this workout?",
                "Confirm Removal",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            runServerTask(
                    () -> workoutList.removeWorkout(workout),
                    () -> displayWorkouts(workoutList.getWorkoutsByDate()));
        }
    }

    /**
     * Registers a window listener to save workout logs
     * before closing the application.
     */
    private void registerWindowListener() {

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent event) {
                saveAndExit();
            }
        });
    }

    /**
     * Requests the server to save workouts and
     * closes the GUI only if saving succeeds.
     */
    private void saveAndExit() {

        if (busy) {
            return;
        }

        runServerTask(
                () -> {
                    if (!workoutList.saveWorkoutItems()) {
                        throw new IllegalStateException(
                                "Could not save workout logs. Please try again.");
                    }
                },
                this::dispose);
    }

    /**
     * Enables or disables buttons inside a container.
     *
     * @param container the container to inspect
     * @param enabled   whether buttons should be enabled
     */
    private void setButtonsEnabled(Container container, boolean enabled) {

        for (Component component : container.getComponents()) {
            if (component instanceof JButton button) {
                button.setEnabled(enabled);
            }

            if (component instanceof Container child) {
                setButtonsEnabled(child, enabled);
            }
        }
    }

    /**
     * Updates the GUI while a server request is running.
     *
     * @param isBusy true while a request is in progress
     */
    private void setBusy(boolean isBusy) {

        busy = isBusy;

        setButtonsEnabled(getContentPane(), !isBusy);

        setCursor(Cursor.getPredefinedCursor(
                isBusy ? Cursor.WAIT_CURSOR : Cursor.DEFAULT_CURSOR));
    }

    /**
     * Executes a server request without blocking the Swing interface.
     *
     * @param serverAction the HTTP operation to perform
     * @param onSuccess    the GUI update after a successful request
     */
    private void runServerTask(Runnable serverAction, Runnable onSuccess) {

        if (busy) {
            return;
        }

        setBusy(true);

        SwingWorker<Void, Void> worker = new SwingWorker<>() {

            @Override
            protected Void doInBackground() {
                serverAction.run();
                return null;
            }

            @Override
            protected void done() {

                try {
                    get();
                    onSuccess.run();

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();

                    JOptionPane.showMessageDialog(
                            WorkoutLogsGUI.this,
                            "The server request was interrupted.",
                            "Server Error",
                            JOptionPane.ERROR_MESSAGE);

                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();

                    JOptionPane.showMessageDialog(
                            WorkoutLogsGUI.this,
                            cause == null || cause.getMessage() == null
                                    ? "An unexpected server error occurred."
                                    : cause.getMessage(),
                            "Server Error",
                            JOptionPane.ERROR_MESSAGE);

                } finally {
                    setBusy(false);
                }
            }
        };

        worker.execute();
    }

}
