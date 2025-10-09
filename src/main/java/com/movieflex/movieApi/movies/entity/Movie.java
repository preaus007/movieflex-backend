package com.movieflex.movieApi.movies.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    @NotBlank(message = "Movie title is required!")
    private String movieTitle;

    @Column(length = 500)
    private String movieStory;

    @Column(nullable = false, length = 200)
    @NotBlank(message = "Director name is required.")
    private String director;

    @Column(nullable = false, length = 200)
    @NotBlank(message = "Studio name is required.")
    private String studio;

    @ElementCollection
    @CollectionTable(name = "movie_cast")
    private Set<String> movieCast;

    @Column(nullable = false)
    @Min(value = 1888, message = "Invalid release year")
    @Max(value = 2100, message = "Invalid release year")
    private Integer releaseYear;

    private String poster;

    public Movie(String movieTitle, String movieStory, String director, String studio, Set<String> movieCast, Integer releaseYear, String poster) {
        this.movieTitle = movieTitle;
        this.movieStory = movieStory;
        this.director = director;
        this.studio = studio;
        this.movieCast = movieCast;
        this.releaseYear = releaseYear;
        this.poster = poster;
    }
}
