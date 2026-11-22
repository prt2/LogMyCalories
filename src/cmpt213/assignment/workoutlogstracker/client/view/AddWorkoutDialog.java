// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.client.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.time.LocalDate;
import java.time.Duration;

import javax.swing.JOptionPane;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;

import cmpt213.assignment.workoutlogstracker.client.model.WorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.WorkoutLogFactory;

/**
 * Represents a dialog for entering information
 * about a new workout log.
 */
public class AddWorkoutDialog extends JDialog {

    private JComboBox<String> typeComboBox;

    private JTextField nameField;
    private JTextField descriptionField;
    private JTextField caloriesField;

    private JTextField repsField;
    private JTextField knownNameField;

    private JTextField hoursField;
    private JTextField minutesField;
    private JTextField secondsField;

    private JPanel typeSpecificPanel;

    private JButton createButton;
    private JButton cancelButton;

    private DatePicker datePicker;
    private WorkoutLog createdWorkout;

    /**
     * Creates the dialog for adding a workout log.
     *
     * @param parent the main application window
     */
    public AddWorkoutDialog(JFrame parent) {

        super(parent, "Add a Workout Log", true);

        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        createFormPanel();
        createButtonPanel();

        pack();
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    /**
     * Creates the form containing common workout fields
     * and workout type selection.
     */
    private void createFormPanel() {

        JPanel formPanel = new JPanel(new BorderLayout(10, 10));

        formPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel commonPanel = new JPanel(
                new GridLayout(5, 2, 10, 10));

        typeComboBox = new JComboBox<>(
                new String[] { "AMRAP", "Named", "Yoga" });

        nameField = new JTextField(20);
        descriptionField = new JTextField(20);
        caloriesField = new JTextField(20);

        commonPanel.add(new JLabel("Type:"));
        commonPanel.add(typeComboBox);

        commonPanel.add(new JLabel("Name:"));
        commonPanel.add(nameField);

        DatePickerSettings dateSettings = new DatePickerSettings();

        dateSettings.setAllowEmptyDates(false);
        dateSettings.setAllowKeyboardEditing(false);

        datePicker = new DatePicker(dateSettings);

        dateSettings.setDateRangeLimits(
                LocalDate.of(1900, 1, 1), null);

        datePicker.setDate(LocalDate.now());

        commonPanel.add(new JLabel("Date:"));
        commonPanel.add(datePicker);

        commonPanel.add(new JLabel("Description:"));
        commonPanel.add(descriptionField);

        commonPanel.add(new JLabel("Calories Burned:"));
        commonPanel.add(caloriesField);

        typeSpecificPanel = new JPanel(
                new GridLayout(0, 2, 10, 10));

        formPanel.add(commonPanel, BorderLayout.NORTH);
        formPanel.add(typeSpecificPanel, BorderLayout.CENTER);

        add(formPanel, BorderLayout.CENTER);

        typeComboBox.addActionListener(e -> updateTypeSpecificFields());

        updateTypeSpecificFields();
    }

    /**
     * Updates the additional input fields according
     * to the selected workout type.
     */
    private void updateTypeSpecificFields() {

        typeSpecificPanel.removeAll();

        String selectedType = (String) typeComboBox.getSelectedItem();

        switch (selectedType) {

            case "AMRAP":
                repsField = new JTextField(20);

                typeSpecificPanel.add(new JLabel("Number of Reps:"));
                typeSpecificPanel.add(repsField);
                break;

            case "Named":
                knownNameField = new JTextField(20);

                typeSpecificPanel.add(new JLabel("Known Name:"));
                typeSpecificPanel.add(knownNameField);
                break;

            case "Yoga":
                hoursField = new JTextField(20);
                minutesField = new JTextField(20);
                secondsField = new JTextField(20);

                typeSpecificPanel.add(new JLabel("Hours:"));
                typeSpecificPanel.add(hoursField);

                typeSpecificPanel.add(new JLabel("Minutes:"));
                typeSpecificPanel.add(minutesField);

                typeSpecificPanel.add(new JLabel("Seconds:"));
                typeSpecificPanel.add(secondsField);
                break;

            default:
                throw new IllegalStateException(
                        "Unexpected workout type.");
        }

        typeSpecificPanel.revalidate();
        typeSpecificPanel.repaint();

        pack();
    }

    /**
     * Creates the buttons for submitting or cancelling
     * workout creation.
     */
    private void createButtonPanel() {

        JPanel buttonPanel = new JPanel(new FlowLayout());

        createButton = new JButton("Create");
        cancelButton = new JButton("Cancel");

        createButton.addActionListener(e -> createWorkout());

        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(createButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Reads and validates a non-negative integer from a text field.
     *
     * @param field     the text field containing the value
     * @param fieldName the name of the field being validated
     * @return the validated integer
     * @throws IllegalArgumentException if the value is invalid
     */
    private int readNonNegativeInt(JTextField field, String fieldName) {

        int value;

        try {
            value = Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    fieldName + " must be a valid integer.");
        }

        if (value < 0) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be negative.");
        }

        return value;
    }

    /**
     * Validates the entered information and creates
     * the appropriate workout log.
     */
    private void createWorkout() {

        try {
            String name = nameField.getText().trim();
            LocalDate date = datePicker.getDate();
            String description = descriptionField.getText();

            if (name.isEmpty()) {
                throw new IllegalArgumentException(
                        "Workout name cannot be empty.");
            }

            if (date == null) {
                throw new IllegalArgumentException(
                        "Please select a workout date.");
            }

            int calories = readNonNegativeInt(
                    caloriesField, "Calories burned");

            String selectedType = (String) typeComboBox.getSelectedItem();

            switch (selectedType) {

                case "AMRAP":
                    int reps = readNonNegativeInt(
                            repsField, "Number of reps");

                    createdWorkout = WorkoutLogFactory.getInstance(
                            name, date, description, calories, reps);
                    break;

                case "Named":
                    String knownName = knownNameField.getText().trim();

                    if (knownName.isEmpty()) {
                        throw new IllegalArgumentException(
                                "Known name cannot be empty.");
                    }

                    createdWorkout = WorkoutLogFactory.getInstance(
                            name, date, description, calories, knownName);
                    break;

                case "Yoga":
                    int hours = readNonNegativeInt(
                            hoursField, "Hours");

                    int minutes = readNonNegativeInt(
                            minutesField, "Minutes");

                    int seconds = readNonNegativeInt(
                            secondsField, "Seconds");

                    Duration duration = Duration.ofHours(hours)
                            .plusMinutes(minutes)
                            .plusSeconds(seconds);

                    createdWorkout = WorkoutLogFactory.getInstance(
                            name, date, description, calories, duration);
                    break;

                default:
                    throw new IllegalStateException(
                            "Unexpected workout type.");
            }

            dispose();

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Returns the workout created by the dialog.
     *
     * @return the created workout, or null if cancelled
     */
    public WorkoutLog getCreatedWorkout() {
        return createdWorkout;
    }

}
