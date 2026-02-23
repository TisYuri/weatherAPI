package Yuri.Nunes.dto;

public record WeatherResponseDTO(
        String city,

        Double temperature,

        String description

){
    public static WeatherResponseDTO weatherResponse(){
        return new WeatherResponseDTO(
                "São paulo",
                25.9,
                "Sunny"
        );
    }

}
