package com.movieflex.movieApi.movies.controller;

import com.movieflex.movieApi.movies.service.FileService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

@RestController
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@RequestMapping("/file/")
public class FileController {
    private final FileService fileService;

    @Value("${project.poster}")
    private String path;

    @PostMapping("/upload")
    private ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        String uploadedFileName = String.valueOf(fileService.uploadFile(path, file));
        return ResponseEntity.ok().body("File uploaded: " + uploadedFileName);
    }

    @GetMapping("/{fileName}")
    private void getResourceFile(@PathVariable String fileName, HttpServletResponse response) throws IOException {
        InputStream resourceFile = fileService.getResourceFile(path, fileName).getBody();
        response.setContentType(MediaType.IMAGE_PNG_VALUE);
        StreamUtils.copy(Objects.requireNonNull(resourceFile), response.getOutputStream());
    }
}
