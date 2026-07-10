package com.microservice.movie_streaming_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class MovieCatalogService {

    public static final String CATALOG_SERVICE = "http://movie-catalog-service";

    private final RestTemplate restTemplate;

    public MovieCatalogService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getMoviePath(Long id){
       var response = restTemplate.getForEntity(CATALOG_SERVICE +"/api/v1/movies/movie-info/find-path/{id}", String.class,id);
       return response.getBody();
    }
}
