
package cmpt213.assignment.workoutlogstracker.client.control;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Handles HTTP communication between the workout tracker
 * client and the Spring Boot web server.
 */
public class WorkoutServerClient {

    private static final String BASE_URL = "http://localhost:8080";

    private final HttpClient httpClient;

    /**
     * Creates a client for communicating with the server.
     */
    public WorkoutServerClient() {
        httpClient = HttpClient.newHttpClient();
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
}
