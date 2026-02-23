package Yuri.Nunes.controller;

import Yuri.Nunes.dto.WeatherResponseDTO;
import Yuri.Nunes.service.WeatherService;
import Yuri.Nunes.service.WeatherServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @Autowired
    WeatherServiceImpl weatherService;

    @GetMapping("/{city}")
    public WeatherResponseDTO findWeatherByCity(@PathVariable String city){
       return weatherService.getWeather( city);
    }
}
