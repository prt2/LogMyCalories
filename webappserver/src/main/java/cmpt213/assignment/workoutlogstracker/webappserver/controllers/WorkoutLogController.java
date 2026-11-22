
package cmpt213.assignment.workoutlogstracker.webappserver.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import cmpt213.assignment.workoutlogstracker.webappserver.control.WorkoutLogList;
import cmpt213.assignment.workoutlogstracker.webappserver.model.WorkoutLog;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cmpt213.assignment.workoutlogstracker.webappserver.model.AMRAPWorkoutLog;

import java.time.Duration;

import cmpt213.assignment.workoutlogstracker.webappserver.model.NamedWorkoutLog;
import cmpt213.assignment.workoutlogstracker.webappserver.model.YogaWorkoutLog;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
/**
 * Handles REST API requests for the Workout Logs Tracker.
 */
@RestController
public class WorkoutLogController {

    
    private final WorkoutLogList workoutList;

    /**
     * Initializes the workout list and loads previously saved workouts.
     */
    public WorkoutLogController() {
        workoutList = new WorkoutLogList();

        if (!workoutList.loadWorkoutItems()) {
            throw new IllegalStateException(
                    "Could not load saved workout logs.");
        }
    }


    /**
     * Checks whether the web server is running.
     *
     * @return server status message
     */
    @GetMapping("/ping")
    public String ping() {
        return "System is up!";
    }

    /**
     * Returns all workout logs sorted by date.
     *
     * @return the list of workout logs
     */
    @GetMapping("/listAll")
    public List<WorkoutLog> listAll() {
        return workoutList.getWorkoutsByDate();
    }


/**
 * Represents the information needed to create an AMRAP workout.
 */
public record AMRAPRequest(
        String name,
        String date,
        String description,
        int caloriesBurned,
        int reps) {
}

/**
 * Adds an AMRAP workout to the server.
 *
 * @param request the workout information received as JSON
 * @return the updated workout list
 */
@PostMapping("/addWorkoutLog/amrap")
public ResponseEntity<List<WorkoutLog>> addAMRAP(
        @RequestBody AMRAPRequest request) {

    WorkoutLog workout = new AMRAPWorkoutLog(
            request.name(),
            LocalDate.parse(request.date()),
            request.description(),
            request.caloriesBurned(),
            request.reps());

    workoutList.addWorkout(workout);

    return ResponseEntity.status(HttpStatus.CREATED)
            .body(workoutList.getWorkoutsByDate());
}


/**
 * Represents the information needed to create a Named workout.
 */
public record NamedRequest(
        String name,
        String date,
        String description,
        int caloriesBurned,
        String knownName) {
}

/**
 * Adds a Named workout to the server.
 *
 * @param request the workout information
 * @return the updated workout list
 */
@PostMapping("/addWorkoutLog/named")
public ResponseEntity<List<WorkoutLog>> addNamed(
        @RequestBody NamedRequest request) {

    WorkoutLog workout = new NamedWorkoutLog(
            request.name(),
            LocalDate.parse(request.date()),
            request.description(),
            request.caloriesBurned(),
            request.knownName());

    workoutList.addWorkout(workout);

    return ResponseEntity.status(HttpStatus.CREATED)
            .body(workoutList.getWorkoutsByDate());
}


/**
 * Represents the information needed to create a Yoga workout.
 */
public record YogaRequest(
        String name,
        String date,
        String description,
        int caloriesBurned,
        long duration) {
}

/**
 * Adds a Yoga workout to the server.
 *
 * @param request the workout information
 * @return the updated workout list
 */
@PostMapping("/addWorkoutLog/yoga")
public ResponseEntity<List<WorkoutLog>> addYoga(
        @RequestBody YogaRequest request) {

    WorkoutLog workout = new YogaWorkoutLog(
            request.name(),
            LocalDate.parse(request.date()),
            request.description(),
            request.caloriesBurned(),
            Duration.ofSeconds(request.duration()));

    workoutList.addWorkout(workout);

    return ResponseEntity.status(HttpStatus.CREATED)
            .body(workoutList.getWorkoutsByDate());
}


/**
 * Saves all workout logs to the server's JSON file.
 *
 * @return a message indicating whether saving succeeded
 */
@GetMapping("/exit")
public ResponseEntity<String> exit() {

    if (workoutList.saveWorkoutItems()) {
        return ResponseEntity.ok("Workout logs saved successfully.");
    }

    return ResponseEntity
            .internalServerError()
            .body("Failed to save workout logs.");
}


/**
 * Represents a request to remove a workout by its index.
 *
 * @param index the zero-based workout index
 */
public record RemoveWorkoutRequest(int index) {
}

/**
 * Removes a workout log from the server.
 *
 * @param request the workout index received as JSON
 * @return the updated workout list or an error response
 */
@PostMapping("/removeWorkoutLog")
public ResponseEntity<?> removeWorkout(
        @RequestBody RemoveWorkoutRequest request) {

    int index = request.index();

    if (index < 0 || index >= workoutList.size()) {
        return ResponseEntity.badRequest()
                .body("Invalid workout index.");
    }

    workoutList.removeWorkout(index);

    return ResponseEntity.status(HttpStatus.CREATED)
            .body(workoutList.getWorkoutsByDate());
}


}
