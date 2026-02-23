package Yuri.Nunes.service;


import Yuri.Nunes.dto.WeatherResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class WeatherService implements WeatherServiceImpl{


    @Override
    public WeatherResponseDTO getWeather(String city) {
        return WeatherResponseDTO.weatherResponse();
    }
}
