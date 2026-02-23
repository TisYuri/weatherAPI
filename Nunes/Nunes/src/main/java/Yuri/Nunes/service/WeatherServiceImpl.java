package Yuri.Nunes.service;

import Yuri.Nunes.dto.WeatherResponseDTO;

public interface WeatherServiceImpl {
    WeatherResponseDTO getWeather(String city);
}
