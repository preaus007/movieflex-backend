package com.movieflex.movieApi.movies.service;

import com.movieflex.movieApi.movies.entity.Movie;
import com.movieflex.movieApi.movies.repository.MovieRepository;
import com.movieflex.movieApi.movies.request.AddNewMovieRequest;
import com.movieflex.movieApi.movies.response.MovieResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor(onConstructor_ =  @Autowired)
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final FileService fileService;

    @Value("${project.poster}")
    private String path;

    @Value("${base.url}")
    private String baseUrl;

    @Override
    public MovieResponse addNewMovie(MultipartFile poster, AddNewMovieRequest addNewMovie) throws IOException {
        // 1. Upload a file
        String uploadedFileName = fileService.uploadFile(path, poster).getBody();
        // 2. set the filed "poster"
        addNewMovie.setPoster(uploadedFileName);
        // 3. map dto to movie obj
        Movie movie = new Movie(
                addNewMovie.getMovieTitle(),
                addNewMovie.getMovieStory(),
                addNewMovie.getDirector(),
                addNewMovie.getStudio(),
                addNewMovie.getMovieCast(),
                addNewMovie.getReleaseYear(),
                addNewMovie.getPoster()
        );
        // 4. save the movie obj to DB
        movieRepository.save(movie);
        // 5. generate the posterUrl
        String posterUrl = baseUrl + "/api/v1/file/" + uploadedFileName;
        // 6. map movie obj to DTO and return as res
        return new MovieResponse(
                movie.getMovieTitle(),
                movie.getMovieStory(),
                movie.getDirector(),
                movie.getStudio(),
                movie.getMovieCast(),
                movie.getReleaseYear(),
                movie.getPoster(),
                posterUrl
        );
    }

    @Override
    public MovieResponse getMovieById(Long id) {
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found"));

        String posterUrl = baseUrl + "/api/v1/file/" + movie.getPoster();

        return new MovieResponse(
                movie.getMovieTitle(),
                movie.getMovieStory(),
                movie.getDirector(),
                movie.getStudio(),
                movie.getMovieCast(),
                movie.getReleaseYear(),
                movie.getPoster(),
                posterUrl
        );

    }

    @Override
    public List<MovieResponse> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();

        List<MovieResponse> movieResponses = new ArrayList<>();

        for(Movie movie : movies) {
            String posterUrl = baseUrl + "/api/v1/file/" + movie.getPoster();

            movieResponses.add(new MovieResponse(
                    movie.getMovieTitle(),
                    movie.getMovieStory(),
                    movie.getDirector(),
                    movie.getStudio(),
                    movie.getMovieCast(),
                    movie.getReleaseYear(),
                    movie.getPoster(),
                    posterUrl
            ));
        }

        return movieResponses;
    }
}
