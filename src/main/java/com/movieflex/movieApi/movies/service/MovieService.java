package com.movieflex.movieApi.movies.service;

import com.movieflex.movieApi.movies.request.AddNewMovieRequest;
import com.movieflex.movieApi.movies.response.MovieResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface MovieService {

    MovieResponse addNewMovie(MultipartFile poster, AddNewMovieRequest addNewMovie) throws IOException;
    MovieResponse getMovieById(Long id);
    List<MovieResponse> getAllMovies();
    MovieResponse updateMovie(Long id, AddNewMovieRequest addNewMovie, MultipartFile file) throws IOException;
    String deleteMovie(Long id) throws IOException;
}
