package com.bookmyshow.bookmyshow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyshow.bookmyshow.model.MoviesName;

public interface MoviesRepository extends JpaRepository<MoviesName, Integer>
{

}
