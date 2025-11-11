package com.example.skycast

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private val API_KEY = "72c30aaba2cb675054691fc85727c257"  // Replace with your OpenWeatherMap API key

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etCity = findViewById<EditText>(R.id.etCity)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val tvCity = findViewById<TextView>(R.id.tvCity)
        val tvTemp = findViewById<TextView>(R.id.tvTemp)
        val tvCondition = findViewById<TextView>(R.id.tvCondition)
        val tvHumidity = findViewById<TextView>(R.id.tvHumidity)
        val tvWind = findViewById<TextView>(R.id.tvWind)

        btnSearch.setOnClickListener {
            val city = etCity.text.toString()
            if (city.isNotEmpty()) {
                getWeatherData(city, tvCity, tvTemp, tvCondition, tvHumidity, tvWind)
            } else {
                Toast.makeText(this, "Enter a city name!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun getWeatherData(
        city: String,
        tvCity: TextView,
        tvTemp: TextView,
        tvCondition: TextView,
        tvHumidity: TextView,
        tvWind: TextView
    ) {
        val call = RetrofitInstance.api.getWeatherData(city, API_KEY)

        call.enqueue(object : Callback<WeatherData> {
            override fun onResponse(call: Call<WeatherData>, response: Response<WeatherData>) {
                if (response.isSuccessful) {
                    val data = response.body()
                    if (data != null) {
                        tvCity.text = "${data.name}"
                        tvTemp.text = "${data.main.temp}°C"
                        tvCondition.text = data.weather[0].description
                        tvHumidity.text = "Humidity: ${data.main.humidity}%"
                        tvWind.text = "Wind: ${data.wind.speed} m/s"
                    }
                } else {
                    Toast.makeText(this@MainActivity, "City not found!", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<WeatherData>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
