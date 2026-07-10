package com.microservice.movie_catalog_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservice.movie_catalog_service.entity.MovieInfo;

@Repository
public interface  MovieInfoRepository extends JpaRepository<MovieInfo, Long> {

}
