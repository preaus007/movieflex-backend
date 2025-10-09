package com.movieflex.movieApi.movies.request;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddNewMovieRequest {

    @NotBlank(message = "Movie title is required!")
    private String movieTitle;

    private String movieStory;

    @NotBlank(message = "Director name is required.")
    private String director;

    @NotBlank(message = "Studio name is required.")
    private String studio;

    private Set<String> movieCast;

    @Min(value = 1888, message = "Invalid release year")
    @Max(value = 2100, message = "Invalid release year")
    private Integer releaseYear;

    private String posterUrl;

}