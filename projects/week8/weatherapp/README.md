# Weather Information App

## Overview
This Java application provides real-time weather updates for a specified location using the OpenWeatherMap API. It features a user-friendly GUI built with JavaFX that displays weather details, including temperature, humidity, wind speed, and current conditions. Weather icons visually represent the conditions, and a history log tracks recent searches with timestamps. The app also supports dynamic background changes based on the time of day.

## Features
- **API Integration:** Retrieves real-time weather data using OpenWeatherMap.
- **GUI Design:** Built with JavaFX, offering a clean and intuitive interface.
- **Weather Display:** Shows temperature, humidity, wind speed, and weather conditions.
- **Icon Representation:** Displays icons corresponding to the current weather.
- **Forecast Display:** (Optional extension) A section for short-term forecasts.
- **Unit Conversion:** Toggle between Celsius and Fahrenheit for temperature (and wind speed conversion).
- **Error Handling:** Alerts users for invalid input or API request failures.
- **History Tracking:** Logs recent weather searches with timestamps.
- **Dynamic Backgrounds:** Adjusts the background based on the time of day.

## How to Run
1. Ensure you have JDK 8 (or higher) installed.
2. Set up JavaFX in your project (if not bundled with your JDK).
3. Add the external JSON library ([org.json](https://github.com/stleary/JSON-java)) to your project’s build path.
4. Replace `YOUR_API_KEY` in the source code with your OpenWeatherMap API key.
5. Compile and run the `WeatherApp.java` file.
6. Enter a location (city name or coordinates) and click the "Search" button to view the weather information.

## Notes
- Further enhancements can include a complete unit conversion implementation and forecast display.
- Error handling is provided for common issues like invalid input and network errors.
