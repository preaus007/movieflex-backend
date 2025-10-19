package com.movieflex.movieApi.movies.service;

import com.movieflex.movieApi.movies.request.AddNewMovieRequest;
import com.movieflex.movieApi.movies.response.MovieResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface MovieService {

    MovieResponse addNewMovie(MultipartFile poster, AddNewMovieRequest addNewMovie) throws IOException;
    MovieResponse getMovieById(Long id);
    Page<MovieResponse> getAllMovies(Integer page, Integer size);
    MovieResponse updateMovie(Long id, MultipartFile file, AddNewMovieRequest addNewMovie) throws IOException;
    String deleteMovie(Long id) throws IOException;
}
