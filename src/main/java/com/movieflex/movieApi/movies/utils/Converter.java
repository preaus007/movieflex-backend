package com.movieflex.movieApi.movies.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.movieflex.movieApi.movies.request.AddNewMovieRequest;

public class Converter {
    public static AddNewMovieRequest convertToObject(String data) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(data, AddNewMovieRequest.class);
    }
}
