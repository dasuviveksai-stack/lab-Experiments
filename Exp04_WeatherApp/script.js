function getWeather() {
  var cityName = document.getElementById("city").value.trim();
  var result = document.getElementById("result");
  var apiKey = "YOUR_OPENWEATHER_API_KEY";

  if (cityName === "") {
    alert("Please enter a city name!");
    return;
  }

  if (apiKey === "YOUR_OPENWEATHER_API_KEY") {
    result.innerHTML =
      "<p style='color:#b00020;'>Add your OpenWeatherMap API key in script.js to run this experiment.</p>";
    return;
  }

  var url =
    "https://api.openweathermap.org/data/2.5/weather?q=" +
    encodeURIComponent(cityName) +
    "&appid=" +
    apiKey +
    "&units=metric";

  fetch(url)
    .then(function (response) {
      if (!response.ok) {
        throw new Error("Request failed");
      }
      return response.json();
    })
    .then(function (data) {
      var temperature = data.main.temp;
      var description = data.weather[0].description;

      result.innerHTML =
        "<h2>City: " + cityName + "</h2>" +
        "<p>Temperature: " + temperature + " C</p>" +
        "<p>Condition: " + description + "</p>";
    })
    .catch(function (error) {
      result.innerHTML =
        "<p style='color:red;'>City not found or error occurred!</p>";
      console.log("Error:", error);
    });
}
