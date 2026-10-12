// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 1

package cmpt213.assignment.workoutlogstracker;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Represents the text-based menu for the workout logs tracker application.
 */
public class TextMenu {

    private String title;
    private String[] menuOptions; 
    private Scanner scanner;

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

        System.out.print("Choose an option by entering 1-" + menuOptions.length + ": "); 


    }

    /**
     * Reads and validates the user's menu choice.
     * 
     * @return the user's choice as an integer
     */
    public int readUserInput() {

        int userInput = scanner.nextInt();

        while (userInput < 1 || userInput > menuOptions.length) {
            System.out.print("Invalid input. Please enter a number between 1 and " 
                                + menuOptions.length + ": ");
            userInput = scanner.nextInt();
        }
        scanner.nextLine();

        return userInput;

    }

    /**
     * Method to handle the user's choice and perform the corresponding action.
     *
     * @param choice the user's choice
     * @param workoutItems the list of workout items
     * @return true if the user wants to exit, false otherwise
     */
    public boolean handleUserChoice(int choice, ArrayList<WorkoutLogItem> workoutItems) {
        switch (choice) {
            case 1:
                listAllItems(workoutItems);
                break;
            case 2:
                WorkoutLogItem newItem = addWorkoutItem();
                workoutItems.add(newItem);
                System.out.println(
                        newItem.getName() + " has been added to the list."
                );
                break;
            case 3:
                removeWorkoutItem(workoutItems);
                break;
            case 4:
                listItemsByCaloriesBurned(workoutItems);
                break;
            case 5:
                showCaloriesSummary(workoutItems);
                break;
            case 6:
                return true;
            default:
                assert false;
        }

        return false;
    }

    /**
     * Constructor to initialize the text menu with a title.
     *
     * @param title the title of the menu, cannot be empty
     */
    public TextMenu(String title) {
        this.title = title;
        this.menuOptions = new String[] {
            "List all items",
            "Add an item",
            "Remove an item",
            "List items by calories burned",
            "Show calories summary",
            "Exit"
        };
        this.scanner = new Scanner(System.in);
    }

    /**
     * Method to list all workout items in the application.
     *
     * @param workoutItems the list of workout items to display
     */
    public void listAllItems(ArrayList<WorkoutLogItem> workoutItems) {
        if (workoutItems.isEmpty()) {
            System.out.println("No items to show.");
            return;
        } 
        workoutItems.sort(Comparator.comparing(WorkoutLogItem::getDate));
        for (int i = 0; i < workoutItems.size(); i++) {
            System.out.println("#" + (i + 1));
            System.out.println(workoutItems.get(i));
        }
    }

    /**
     * Method to add a new workout item to the application.
     *
     * @return the newly created workout item
     */
    public WorkoutLogItem addWorkoutItem() {
        System.out.print("Enter the name of the workout log item: ");
        String name = scanner.nextLine();

        while (name.trim().isEmpty()) {
            System.out.println("Error: name cannot be empty.");
            System.out.print("Enter the name of the workout log item: ");
            name = scanner.nextLine();
        }

        System.out.print("Enter the year of the workout (e.g., 2026): ");
        int yearInput = scanner.nextInt();
        scanner.nextLine(); 

        while (yearInput < 1900) {
            System.out.println("Error: year must be at least 1900.");
            System.out.print("Enter the year of the workout (e.g., 2026): ");
            yearInput = scanner.nextInt();
            scanner.nextLine(); 
        }

        System.out.print("Enter the month of the workout (1-12): ");
        int monthInput = scanner.nextInt();
        scanner.nextLine(); 

        while (monthInput < 1 || monthInput > 12) {
            System.out.println("Error: month must be between 1 and 12.");
            System.out.print("Enter the month of the workout (1-12): ");
            monthInput = scanner.nextInt();
            scanner.nextLine(); 
        }

        System.out.print("Enter the day of the workout (1-28/29/30/31): ");
        int dayInput = scanner.nextInt();
        scanner.nextLine(); 

        LocalDate date = null;

        while (date == null) {
            try {
                date = LocalDate.of(yearInput, monthInput, dayInput);
            } catch (DateTimeException e) {
                System.out.println("Error: this date does not exist.");
            
                System.out.print("Enter the day of the workout (1-28/29/30/31): ");
                dayInput = scanner.nextInt();
                scanner.nextLine();  
            }
        }


        System.out.print("Enter the description of the workout: ");
        String descriptionInput = scanner.nextLine();

        System.out.print("Enter the amount of calories burned in this workout: ");
        int caloriesBurned = scanner.nextInt();
        scanner.nextLine(); 

        while (caloriesBurned < 0) {
            System.out.println("Error: calories burned cannot be negative.");
            System.out.print("Enter the amount of calories burned in this workout: ");
            caloriesBurned = scanner.nextInt();
            scanner.nextLine();    
        }

        return new WorkoutLogItem(name, date, descriptionInput, caloriesBurned);
    }

    /**
     * Method to remove a workout item from the application.
     *
     * @param workoutItems the list of workout items
     */
    public void removeWorkoutItem(ArrayList<WorkoutLogItem> workoutItems) {

        if (workoutItems.isEmpty()) {
            System.out.println("No items to show.");
            return;
        }

        listAllItems(workoutItems);
 
        System.out.print(
        "Enter the item number you want to remove (0 to cancel): ");
        int itemNumber = scanner.nextInt();
        scanner.nextLine(); 

        while (itemNumber < 0 || itemNumber > workoutItems.size()) {
            System.out.println("Invalid selection. Enter a number between: 0 and "
                                + workoutItems.size());
            System.out.print(
            "Enter the item number you want to remove (0 to cancel): ");
            itemNumber = scanner.nextInt();
            scanner.nextLine(); 
        }

        if (itemNumber == 0) {
            System.out.println("Removal cancelled.");
            return;
        }

        WorkoutLogItem removedItem = workoutItems.remove(itemNumber - 1);
        System.out.println(removedItem.getName() + " has been removed from the list.");
    }

    /**
     * Method to list workout items sorted by calories burned.
     *
     * @param workoutItems the list of workout items to display
     */
    public void listItemsByCaloriesBurned(ArrayList<WorkoutLogItem> workoutItems) {
        if (workoutItems.isEmpty()) {
            System.out.println("No items to show.");
            return;
        }

        AtomicInteger counter = new AtomicInteger(1);
        
        workoutItems.stream()
            .sorted(Comparator.comparingInt(WorkoutLogItem::getCaloriesBurned))
            .forEach(item -> {
                System.out.println("#" + counter.getAndIncrement());
                System.out.println(item);
            });
    }

    /**
     * Method to show a summary of calories burned in the workout items.
     *
     * @param workoutItems the list of workout items to summarize
     */
    public void showCaloriesSummary(ArrayList<WorkoutLogItem> workoutItems) {
        if (workoutItems.isEmpty()) {
            System.out.println("No items to show.");
            return;
        }

        int totalCalories = workoutItems.stream()
            .mapToInt(WorkoutLogItem::getCaloriesBurned)
            .sum();

        WorkoutLogItem highestCalories = workoutItems.stream()
            .max(Comparator.comparingInt(WorkoutLogItem::getCaloriesBurned))
            .get();
        
        WorkoutLogItem lowestCalories = workoutItems.stream()
            .min(Comparator.comparingInt(WorkoutLogItem::getCaloriesBurned))
            .get();


        System.out.println("Total calories burned: " + totalCalories + " calories.");

        System.out.println("Lowest calories burned workout:");
        System.out.println(lowestCalories);

        System.out.println("Highest calories burned workout:");
        System.out.println(highestCalories);
    }

}


