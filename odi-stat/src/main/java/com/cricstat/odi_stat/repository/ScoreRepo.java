package com.cricstat.odi_stat.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cricstat.odi_stat.entity.ScoreData;

public interface ScoreRepo extends JpaRepository<ScoreData, Integer> {

}
