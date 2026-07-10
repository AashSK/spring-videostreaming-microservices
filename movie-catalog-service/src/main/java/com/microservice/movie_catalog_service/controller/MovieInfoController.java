package com.microservice.movie_catalog_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.movie_catalog_service.entity.MovieInfo;
import com.microservice.movie_catalog_service.repository.MovieInfoRepository;



@RestController
@RequestMapping("/api/v1/movies")
public class MovieInfoController {

    private final MovieInfoRepository movieInfoRepository;
    
    public MovieInfoController(MovieInfoRepository movieInfoRepository) {
        this.movieInfoRepository = movieInfoRepository;
    }

    @PostMapping("movie-info/save")
    public ResponseEntity<List<MovieInfo>> saveAllMovies(@RequestBody List<MovieInfo> movieInfoList) {
        
        List<MovieInfo> savedMovies= movieInfoRepository.saveAll(movieInfoList);
        
        return new ResponseEntity<>(savedMovies, HttpStatus.OK);
    }

    @GetMapping("movie-info/list")
    public ResponseEntity<List<MovieInfo>> getAllMovies() {
        List<MovieInfo> retrievedMovies= movieInfoRepository.findAll();
        return new ResponseEntity<>(retrievedMovies, HttpStatus.OK);
    }

    @GetMapping("movie-info/find-path/{id}")
    public ResponseEntity<String> findPathById(@PathVariable("id") Long id) {
        Optional<MovieInfo> movieInfo = movieInfoRepository.findById(id);
        return new ResponseEntity<>(movieInfo
            .map(MovieInfo::getPath)
            .orElse(null),
             HttpStatus.OK);
    }

}
