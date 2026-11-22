// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.client.textui;

import java.time.DateTimeException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import cmpt213.assignment.workoutlogstracker.client.control.WorkoutLogList;
import cmpt213.assignment.workoutlogstracker.client.model.AMRAPWorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.NamedWorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.WorkoutLog;
import cmpt213.assignment.workoutlogstracker.client.model.WorkoutLogFactory;
import cmpt213.assignment.workoutlogstracker.client.model.YogaWorkoutLog;

/**
 * Represents the text-based menu for the workout logs tracker application.
 */
public class TextMenu {

    private String title;
    private String[] menuOptions;
    private Scanner scanner;
    private final WorkoutLogList workoutList;

    /**
     * Method to get the title of the menu.
     *
     * @return the title of the menu
     */
    public String getTitle() {
        return title;
    }

    /**
     * Method to print the menu options
     */
    public void printMenuOptions() {

        int bannerWidth = title.length() + 4;

        System.out.println();

        for (int i = 0; i < bannerWidth; i++) {
            System.out.print("#");

        }
        System.out.println();
        System.out.println("# " + title + " #");
        for (int i = 0; i < bannerWidth; i++) {
            System.out.print("#");
        }
        System.out.println();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MMM dd");

        System.out.println("Today is: " + LocalDate.now().format(formatter));

        for (int i = 0; i < menuOptions.length; i++) {
            System.out.println((i + 1) + ": " + menuOptions[i]);
        }

    }

    /**
     * Reads and validates the user's menu choice.
     *
     * @return the user's choice as an integer
     */
    public int readUserInput() {
        while (true) {
            int userInput = readInt("Choose an option by entering 1-"
                    + menuOptions.length + ": ");

            if (userInput >= 1 && userInput <= menuOptions.length) {
                return userInput;
            }

            System.out.println("Invalid input. Please enter a number between 1 and "
                    + menuOptions.length + ".");
        }
    }

    /**
     * Reads a valid integer from the user.
     *
     * @param prompt the message to display before reading input
     * @return the entered integer
     */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid integer.");
            }
        }
    }

    /**
     * Reads a non-negative integer from the user.
     *
     * @param prompt the message to display before reading input
     * @return a non-negative integer
     */
    private int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println("Error: value cannot be negative.");
        }
    }

    /**
     * Reads and validates the workout log type.
     *
     * @param prompt the message to display before reading input
     * @return the selected type as a character
     */
    private char readWorkoutType(String prompt) {
        while (true) {
            System.out.print(prompt);
            String type = scanner.nextLine().trim().toLowerCase();
            if (type.equals("a") || type.equals("n") || type.equals("y")) {
                return type.charAt(0);
            }
            System.out.println("Error: type must be a/n/y.");
        }
    }

    /**
     * Method to handle the user's choice and perform the corresponding action.
     *
     * @param choice the user's choice
     * @return true if the user wants to exit, false otherwise
     */
    public boolean handleUserChoice(int choice) {
        switch (choice) {
            case 1:
                listAllItems();
                break;
            case 2:
                addWorkoutItem();
                break;
            case 3:
                removeWorkoutItem();
                break;
            case 4:
                listItemsByCaloriesBurned();
                break;
            case 5:
                showCaloriesSummary();
                break;
            case 6:
                listItemsByType();
                break;
            case 7:
                return true;
            default:
                assert false;
        }
        return false;
    }

    /**
     * Constructor to initialize the text menu with a title.
     *
     * @param title       the title of the menu, cannot be empty
     * @param workoutList the list of workout items
     */
    public TextMenu(String title, WorkoutLogList workoutList) {
        this.title = title;
        this.workoutList = workoutList;
        this.menuOptions = new String[] {
                "List all items",
                "Add an item",
                "Remove an item",
                "List items by calories burned",
                "Show calories summary",
                "List all items of the same type",
                "Exit"
        };
        this.scanner = new Scanner(System.in);
    }

    /**
     * Method to display a numbered list of workout items.
     *
     * @param workoutItems the list of workout items to display
     */
    private void displayWorkoutItems(List<WorkoutLog> workoutItems) {
        if (workoutItems.isEmpty()) {
            System.out.println("No items to show.");
            return;
        }

        for (int i = 0; i < workoutItems.size(); i++) {
            System.out.println("#" + (i + 1));
            System.out.println(workoutItems.get(i));
        }
    }

    /**
     * Method to list all workout items in the application.
     */
    public void listAllItems() {
        displayWorkoutItems(workoutList.getWorkoutsByDate());
    }

    /**
     * Reads and validates the date of a workout item.
     *
     * @return the workout date
     */
    private LocalDate readWorkoutDate() {
        int yearInput = readInt("Enter the year of the workout (e.g., 2026): ");
        while (yearInput < 1900) {
            System.out.println("Error: year must be at least 1900.");
            yearInput = readInt("Enter the year of the workout (e.g., 2026): ");
        }

        int monthInput = readInt("Enter the month of the workout (1-12): ");
        while (monthInput < 1 || monthInput > 12) {
            System.out.println("Error: month must be between 1 and 12.");
            monthInput = readInt("Enter the month of the workout (1-12): ");
        }

        int dayInput = readInt("Enter the day of the workout (1-28/29/30/31): ");
        while (true) {
            try {
                return LocalDate.of(yearInput, monthInput, dayInput);
            } catch (DateTimeException e) {
                System.out.println("Error: this date does not exist.");
                dayInput = readInt("Enter the day of the workout (1-28/29/30/31): ");
            }
        }
    }

    /**
     * Method to add a new workout item to the application.
     */
    public void addWorkoutItem() {
        System.out.print("Enter the name of the workout log item: ");
        String name = scanner.nextLine();
        while (name.trim().isEmpty()) {
            System.out.println("Error: name cannot be empty.");
            System.out.print("Enter the name of the workout log item: ");
            name = scanner.nextLine();
        }

        LocalDate date = readWorkoutDate();

        System.out.print("Enter the description of the workout: ");
        String descriptionInput = scanner.nextLine();
        int caloriesBurned = readNonNegativeInt(
                "Enter the amount of calories burned in this workout: ");

        char type = readWorkoutType(
                "Enter the type of workout log to add (a: AMRAP, n: named, y: yoga): ");
        WorkoutLog newItem;

        switch (type) {
            case 'a':
                int reps = readNonNegativeInt("Enter the number of reps: ");
                newItem = WorkoutLogFactory.getInstance(
                        name, date, descriptionInput, caloriesBurned, reps);
                break;
            case 'n':
                System.out.print("Enter the known name (if unknown type \"unknown\"): ");
                String knownName = scanner.nextLine();
                while (knownName.trim().isEmpty()) {
                    System.out.println("Error: known name must not be empty.");
                    System.out.print("Enter the known name (if unknown type \"unknown\"): ");
                    knownName = scanner.nextLine();
                }
                newItem = WorkoutLogFactory.getInstance(
                        name, date, descriptionInput, caloriesBurned, knownName);
                break;
            case 'y':
                int hours = readNonNegativeInt(
                        "Enter the number of hours of the yoga session: ");
                int minutes = readNonNegativeInt(
                        "Enter the number of minutes of the yoga session: ");
                int seconds = readNonNegativeInt(
                        "Enter the number of seconds of the yoga session: ");
                Duration duration = Duration.ofHours(hours)
                        .plusMinutes(minutes).plusSeconds(seconds);
                newItem = WorkoutLogFactory.getInstance(
                        name, date, descriptionInput, caloriesBurned, duration);
                break;
            default:
                throw new IllegalStateException("Unexpected workout type.");
        }

        workoutList.addWorkout(newItem);
        System.out.println(newItem.getName() + " has been added to the list.");
    }

    /**
     * Method to remove a workout item from the application.
     */
    public void removeWorkoutItem() {
        if (workoutList.isEmpty()) {
            System.out.println("No items to show.");
            return;
        }

        listAllItems();
        int itemNumber = readInt("Enter the item number you want to remove (0 to cancel): ");
        while (itemNumber < 0 || itemNumber > workoutList.size()) {
            System.out.println("Invalid selection. Enter a number between: 0 and "
                    + workoutList.size());
            itemNumber = readInt("Enter the item number you want to remove (0 to cancel): ");
        }

        if (itemNumber == 0) {
            System.out.println("Removal cancelled.");
            return;
        }

        WorkoutLog removedItem = workoutList.removeWorkout(itemNumber - 1);
        System.out.println(removedItem.getName() + " has been removed from the list.");
    }

    /**
     * Method to list workout items sorted by calories burned.
     */
    public void listItemsByCaloriesBurned() {
        displayWorkoutItems(workoutList.getWorkoutsByCalories());
    }

    /**
     * Method to show a summary of calories burned in the workout items.
     */
    public void showCaloriesSummary() {
        if (workoutList.isEmpty()) {
            System.out.println("No items to show.");
            return;
        }

        System.out.println("Total calories burned: "
                + workoutList.getTotalCalories() + " calories.");
        System.out.println("Lowest calories burned workout:");
        System.out.println(workoutList.getLowestCaloriesWorkout());
        System.out.println("Highest calories burned workout:");
        System.out.println(workoutList.getHighestCaloriesWorkout());
    }

    /**
     * Method to list workout items of the selected type.
     */
    public void listItemsByType() {
        char type = readWorkoutType(
                "Enter the type of workout log to list (a: AMRAP, n: named, y: yoga): ");

        List<WorkoutLog> workoutItems;
        switch (type) {
            case 'a':
                workoutItems = workoutList.getWorkoutsByType(AMRAPWorkoutLog.class);
                break;
            case 'n':
                workoutItems = workoutList.getWorkoutsByType(NamedWorkoutLog.class);
                break;
            case 'y':
                workoutItems = workoutList.getWorkoutsByType(YogaWorkoutLog.class);
                break;
            default:
                throw new IllegalStateException("Unexpected workout type.");
        }
        displayWorkoutItems(workoutItems);
    }

    /**
     * Displays an error when workout logs cannot be loaded.
     */
    public void showLoadError() {
        System.out.println("Error: could not load workout items.");
        System.out.println("Exiting to prevent overwriting saved data.");
    }

    /**
     * Displays a message before saving workout logs.
     */
    public void showSavingMessage() {
        System.out.println("Saving the list to ./list.json...");
    }

    /**
     * Displays an error when workout logs cannot be saved.
     */
    public void showSaveError() {
        System.out.println("Error: could not save workout items.");
    }

    /**
     * Displays the goodbye message.
     */
    public void showGoodbye() {
        System.out.println();
        System.out.println("Thanks for using " + title + "!");
    }
}
