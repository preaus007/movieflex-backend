package com.movieflex.movieApi.movies.service;

import com.movieflex.movieApi.exception.FileAlreadyExistsException;
import com.movieflex.movieApi.exception.NotFoundException;
import com.movieflex.movieApi.movies.entity.Movie;
import com.movieflex.movieApi.movies.repository.MovieRepository;
import com.movieflex.movieApi.movies.request.AddNewMovieRequest;
import com.movieflex.movieApi.movies.response.MovieResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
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
        if(Files.exists(Paths.get(path + File.separator + poster.getOriginalFilename()))) {
            throw new FileAlreadyExistsException("File already exists");
        }
        // 1. Upload a file
        String uploadedFileName = fileService.uploadFile(path, poster).getBody();
        // 2. set the filed "poster"
        addNewMovie.setPoster(uploadedFileName);
        // 3. map dto to movie obj
        Movie movie = new Movie(
                null,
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
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new NotFoundException("Movie not found"));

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
    public Page<MovieResponse> getAllMovies(Integer pageNumber, Integer pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        Page<Movie> moviePage = movieRepository.findAll(pageable);

        return moviePage.map(movie -> {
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
        });
    }


    @Override
    public MovieResponse updateMovie(Long id, MultipartFile poster, AddNewMovieRequest updatedMovie) throws IOException {

        // 1. Check if movie obj is already exists
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new NotFoundException("Movie not found"));

        // 2. if file is null do nothing but if file is not null, replace it
        String fileName = movie.getPoster(); // keep existing by default

        if (poster != null && !poster.isEmpty()) {
            // Delete old poster if exists
            Files.deleteIfExists(Paths.get(path + File.separator + movie.getPoster()));

            // Upload new file
            fileName = fileService.uploadFile(path, poster).getBody();
        }

        // 3. set movie dto poster value
        updatedMovie.setPoster(fileName);

        // 4. map it to movie obj
        Movie newMovie = new Movie(
            movie.getId(),
            updatedMovie.getMovieTitle(),
            updatedMovie.getMovieStory(),
            updatedMovie.getDirector(),
            updatedMovie.getStudio(),
            updatedMovie.getMovieCast(),
            updatedMovie.getReleaseYear(),
            updatedMovie.getPoster()
        );

        // 5. save the movie obj
        movieRepository.save(newMovie);

        // 6. generate posterUrl
        String posterUrl = baseUrl + "/api/v1/file/" + fileName;

        // 7. return response
        return new MovieResponse(
            newMovie.getMovieTitle(),
            newMovie.getMovieStory(),
            newMovie.getDirector(),
            newMovie.getStudio(),
            newMovie.getMovieCast(),
            newMovie.getReleaseYear(),
            newMovie.getPoster(),
            posterUrl
        );
    }

    @Override
    public String deleteMovie(Long id) throws IOException {
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new NotFoundException("Movie not found"));
        Files.deleteIfExists(Paths.get(path + File.separator + movie.getPoster()));
        movieRepository.delete(movie);
        return String.format("Movie with id %d was deleted", id);
    }
}



