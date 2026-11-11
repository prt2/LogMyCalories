package cmpt213.assignment.workoutlogstracker.view;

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

        commonPanel.add(new JLabel("Date:"));
        commonPanel.add(new JLabel("Date picker coming next"));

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

        cancelButton.addActionListener(e -> dispose());

        // Workout creation will be implemented next.
        createButton.setEnabled(false);

        buttonPanel.add(createButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }
}
