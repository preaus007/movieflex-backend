package com.movieflex.movieApi.movies.repository;

import com.movieflex.movieApi.movies.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
