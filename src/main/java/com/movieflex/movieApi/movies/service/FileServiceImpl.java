package com.movieflex.movieApi.movies.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public ResponseEntity<String> uploadFile(String path, MultipartFile file) throws IOException {
        if (file.isEmpty() || file.getSize() == 0) {
            return ResponseEntity.badRequest().body("File is empty");
        }

        // Sanitize file name
        String fileName = Paths.get(Objects.requireNonNull(file.getOriginalFilename())).getFileName().toString();

        if (file.getSize() > 2_000_000) { // 2MB
            return ResponseEntity.badRequest().body("File is too large");
        }

        // validate file type
        if (!Objects.requireNonNull(file.getContentType()).startsWith("image/")) {
            return ResponseEntity.badRequest().body("Only images are allowed");
        }

        Path dirPath = Paths.get(path);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }

        Path filePath = dirPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return ResponseEntity.ok("File saved as " + fileName);
    }

    @Override
    public ResponseEntity<InputStream> getResourceFile(String path, String fileName) throws FileNotFoundException {
        String filePath = path + File.separator + fileName;
        return ResponseEntity.ok().body(new FileInputStream(filePath));
    }
}
