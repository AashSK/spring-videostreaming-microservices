package com.microservice.movie_streaming_service.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.movie_streaming_service.service.MovieCatalogService;

@RestController
public class MovieStreamingController {

    @Value("${media.video-dir}")
    private Path videoDir;

    private static final Logger logger = LoggerFactory.getLogger(MovieStreamingController.class);

    private final MovieCatalogService movieCatalogService;

    public MovieStreamingController(MovieCatalogService movieCatalogService) {
        this.movieCatalogService = movieCatalogService;
    }

    @GetMapping("/stream/{videoPath}")
    public ResponseEntity<Resource> streamVideo(@PathVariable("videoPath") String videoPath) throws IOException {
        /* 
        File file = new File(videoPath);
        if (file.exists()) {
            try {
                InputStreamResource isr = new InputStreamResource(new FileInputStream(file));
                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType("video/mp4"))
                        .body(isr);
            } catch (IOException e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        } else {
            return ResponseEntity.notFound().build();
        } */

        logger.info("Request Path is : {}", videoPath);
        Path path = videoDir.resolve(videoPath).normalize();
        logger.info("Video Path is: {}", path);

        // Security check (important)
        if (!path.startsWith(videoDir)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        if (!Files.exists(path) || !Files.isReadable(path)) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .contentType(MediaTypeFactory.getMediaType(resource)
                        .orElse(MediaType.APPLICATION_OCTET_STREAM))
                .contentLength(Files.size(path))
                .body(resource);
    }

    @GetMapping("/stream/with-id/{id}")
    public ResponseEntity<Resource> streamVideoById(@PathVariable("id") Long id) throws IOException {
        String moviePath = movieCatalogService.getMoviePath(id);
        logger.info("Resolved movie path {}", moviePath);
        return streamVideo(moviePath);
    }

}
