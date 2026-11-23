// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.webappserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Workout Logs Tracker web server.
 * Starts the Spring Boot application.
 */
@SpringBootApplication
public class WebappserverApplication {

    /**
     * Starts the Spring Boot server.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(WebappserverApplication.class, args);
    }
}