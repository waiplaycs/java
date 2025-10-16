import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.json.JSONObject; // Requires external JSON library
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class WeatherApp extends Application {
    // Replace with your actual API key from OpenWeatherMap or another weather
    // service
    private final String API_KEY = "cb3b261121f99a6bfeb364d7cf090fa8";

    // History tracking: store recent search entries
    private ArrayList<String> history = new ArrayList<>();

    // GUI components
    private TextField locationField;
    private Label temperatureLabel;
    private Label humidityLabel;
    private Label windSpeedLabel;
    private Label conditionLabel;
    private ImageView weatherIcon;
    private ListView<String> historyListView;
    private ToggleButton unitToggle;

    @Override
    public void start(Stage primaryStage) {
        // Initialize GUI elements
        locationField = new TextField();
        locationField.setPromptText("Enter city name or coordinates");
        Button searchButton = new Button("Search");
        searchButton.setOnAction(e -> searchWeather());

        temperatureLabel = new Label("Temperature: ");
        humidityLabel = new Label("Humidity: ");
        windSpeedLabel = new Label("Wind Speed: ");
        conditionLabel = new Label("Condition: ");
        weatherIcon = new ImageView();

        // Toggle for unit conversion (Celsius <-> Fahrenheit)
        unitToggle = new ToggleButton("°C/°F");
        unitToggle.setOnAction(e -> updateUnits());

        // ListView for history tracking
        historyListView = new ListView<>();

        // Layout setup using VBox and HBox
        VBox inputBox = new VBox(10, locationField, searchButton, unitToggle);
        inputBox.setPadding(new Insets(10));

        VBox weatherInfoBox = new VBox(10, temperatureLabel, humidityLabel, windSpeedLabel, conditionLabel,
                weatherIcon);
        weatherInfoBox.setPadding(new Insets(10));

        HBox mainLayout = new HBox(20, inputBox, weatherInfoBox, historyListView);
        mainLayout.setPadding(new Insets(10));

        // Setup the Scene and Stage
        Scene scene = new Scene(mainLayout, 800, 400);
        primaryStage.setTitle("Weather Information App");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Set a dynamic background based on the time of day
        updateBackground(scene);
    }

    // Fetch weather data when the search button is pressed
    private void searchWeather() {
        String location = locationField.getText().trim();
        if (location.isEmpty()) {
            showError("Please enter a valid location.");
            return;
        }
        try {
            // Retrieve JSON data from the weather API
            String jsonResponse = getWeatherData(location);
            if (jsonResponse == null) {
                showError("Failed to retrieve weather data.");
                return;
            }
            // Update GUI with retrieved data
            updateWeatherDisplay(jsonResponse);
            // Add search entry to history with a timestamp
            String timestamp = LocalDateTime.now().toString();
            history.add(timestamp + " - " + location);
            historyListView.getItems().setAll(history);
        } catch (Exception ex) {
            showError("Error: " + ex.getMessage());
        }
    }

    // Connect to the weather API and return the JSON response as a String
    private String getWeatherData(String location) throws Exception {
        String encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);
        // Example using OpenWeatherMap API (defaulting to metric units)
        String urlString = "http://api.openweathermap.org/data/2.5/weather?q="
                + encodedLocation + "&appid=" + API_KEY + "&units=metric";
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        if (conn.getResponseCode() != 200) {
            BufferedReader errorReader = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
            String errorLine;
            StringBuilder errorContent = new StringBuilder();
            while ((errorLine = errorReader.readLine()) != null) {
                errorContent.append(errorLine);
            }
            errorReader.close();
            System.out.println("API error: " + errorContent.toString()); // 印出錯誤訊息
            return null;
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputLine;
        StringBuilder content = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();
        conn.disconnect();
        return content.toString();
    }

    // Parse the JSON response and update the GUI components with weather
    // information
    private void updateWeatherDisplay(String jsonResponse) {
        JSONObject json = new JSONObject(jsonResponse);
        JSONObject main = json.getJSONObject("main");
        double temp = main.getDouble("temp");
        int humidity = main.getInt("humidity");
        JSONObject wind = json.getJSONObject("wind");
        double windSpeed = wind.getDouble("speed");
        String condition = json.getJSONArray("weather").getJSONObject(0).getString("main");
        String iconCode = json.getJSONArray("weather").getJSONObject(0).getString("icon");

        temperatureLabel.setText("Temperature: " + temp + "°C");
        humidityLabel.setText("Humidity: " + humidity + "%");
        windSpeedLabel.setText("Wind Speed: " + windSpeed + " m/s");
        conditionLabel.setText("Condition: " + condition);

        // Load weather icon using the icon code from the API response
        String iconUrl = "http://openweathermap.org/img/wn/" + iconCode + "@2x.png";
        Image iconImage = new Image(iconUrl);
        weatherIcon.setImage(iconImage);
    }

    // Update unit conversion when toggle is switched (placeholder for full
    // conversion logic)
    private void updateUnits() {
        // You could implement conversion logic here by storing the last fetched data
        // and converting temperature values between Celsius and Fahrenheit.
        // For a full implementation, re-fetch the data with the required unit
        // parameters.
    }

    // Display error messages using an alert dialog
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.showAndWait();
    }

    // Change the background based on the time of day
    private void updateBackground(Scene scene) {
        int hour = LocalDateTime.now().getHour();
        if (hour >= 18 || hour < 6) { // Evening or early morning
            scene.getRoot().setStyle("-fx-background-color: #2c3e50;"); // Dark background for night
        } else {
            scene.getRoot().setStyle("-fx-background-color: #ecf0f1;"); // Light background for day
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
