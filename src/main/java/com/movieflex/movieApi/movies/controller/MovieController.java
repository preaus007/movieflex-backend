package com.movieflex.movieApi.movies.controller;

import com.movieflex.movieApi.movies.request.AddNewMovieRequest;
import com.movieflex.movieApi.movies.response.MovieResponse;
import com.movieflex.movieApi.movies.service.MovieService;
import com.movieflex.movieApi.movies.utils.Converter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping( "/movies" )
@CrossOrigin
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class MovieController {
    private final MovieService movieService;

    @PostMapping("/add")
    public ResponseEntity<MovieResponse> addNewMovie(
            @RequestPart MultipartFile poster, @RequestPart String data) throws IOException {

        AddNewMovieRequest movieDto = Converter.convertToObject(data);
        MovieResponse response = movieService.addNewMovie(poster, movieDto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}")
    public ResponseEntity<MovieResponse> getMovieById(@PathVariable Long id) {
        MovieResponse response = movieService.getMovieById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<MovieResponse>> getAllMovies(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "2") Integer size
    ) {
        return ResponseEntity.ok(movieService.getAllMovies(page, size));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<MovieResponse> updateMovie(@PathVariable Long id,
                                                     @RequestPart MultipartFile poster,
                                                     @RequestPart String data) throws IOException {
        if(poster.isEmpty()){ poster = null;}
        AddNewMovieRequest updatedData = Converter.convertToObject(data);
        return ResponseEntity.ok(movieService.updateMovie(id, poster, updatedData));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable Long id) throws IOException {
        String response = movieService.deleteMovie(id);
        return ResponseEntity.ok(response);
    }


}
