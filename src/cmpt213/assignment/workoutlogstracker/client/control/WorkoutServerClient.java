// Name: Pal Rohit Tilva
// Student ID: 301578957
// Course: CMPT 213
// Assignment: Assignment 4

package cmpt213.assignment.workoutlogstracker.client.control;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.nio.charset.StandardCharsets;

import java.time.Duration;

/**
 * Handles HTTP communication between the workout tracker
 * client and the Spring Boot web server.
 */
public class WorkoutServerClient {

    private static final String BASE_URL = "http://localhost:8080";

    private final HttpClient httpClient;

    /**
     * Creates an HTTP client with a connection timeout.
     */
    public WorkoutServerClient() {
        httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(3))
                .build();
    }

    /**
     * Sends a GET request to the given server endpoint.
     *
     * @param endpoint the REST endpoint to request
     * @return the response body from the server
     * @throws IOException          if the request fails or the server
     *                              returns an unsuccessful status
     * @throws InterruptedException if the request is interrupted
     */
    public String get(String endpoint)
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException(
                    "Server returned HTTP status "
                            + response.statusCode());
        }

        return response.body();
    }

    /**
     * Sends a JSON POST request to the web server.
     *
     * @param endpoint the REST endpoint
     * @param json     the JSON request body
     * @return the response body from the server
     * @throws IOException          if communication fails or the server
     *                              returns an unsuccessful status
     * @throws InterruptedException if the request is interrupted
     */
    public String post(String endpoint, String json)
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .timeout(Duration.ofSeconds(5))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(
                        json, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 201) {
            throw new IOException(
                    "Server returned HTTP status "
                            + response.statusCode()
                            + ": " + response.body());
        }

        return response.body();
    }

}
