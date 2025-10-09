package com.movieflex.movieApi.movies.service;

import com.movieflex.movieApi.movies.request.AddNewMovieRequest;
import com.movieflex.movieApi.movies.response.MovieResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface MovieService {

    MovieResponse addNewMovie(MultipartFile poster, AddNewMovieRequest addNewMovie) throws IOException;
    AddNewMovieRequest getMovieById(Long id);
    List<AddNewMovieRequest> getAllMovies();
}
