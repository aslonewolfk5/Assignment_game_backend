package com.example.game_backend.repository;

import com.example.game_backend.entity.Score;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoreRepository extends JpaRepository<Score, Long> {

    List<Score> findTop10ByGameIdOrderByScoreDesc(Integer gameId);

    List<Score> findTop10ByGameIdAndCountryOrderByScoreDesc(Integer gameId, String country);
}
