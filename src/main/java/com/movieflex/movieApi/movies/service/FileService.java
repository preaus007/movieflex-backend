package com.movieflex.movieApi.movies.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public interface FileService {
    ResponseEntity<String> uploadFile(String path, MultipartFile file) throws IOException;
    ResponseEntity<InputStream> getResourceFile(String path, String fileName) throws FileNotFoundException;
}
