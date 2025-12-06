package com.example.game_backend.controller;

import com.example.game_backend.entity.Player;
import com.example.game_backend.entity.Score;
import com.example.game_backend.repository.PlayerRepository;
import com.example.game_backend.repository.ScoreRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {

    private final ScoreRepository scoreRepository;
    private final PlayerRepository playerRepository;

    public LeaderboardController(ScoreRepository scoreRepository,
                                 PlayerRepository playerRepository) {
        this.scoreRepository = scoreRepository;
        this.playerRepository = playerRepository;
    }

    @PostMapping("/submit")
    public ResponseEntity<Score> submitScore(@RequestBody SubmitScoreRequest request) {
        Optional<Player> playerOpt = playerRepository.findById(request.getUserId());
        if (!playerOpt.isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        Score score = new Score();
        score.setUser(playerOpt.get());
        score.setGameId(request.getGameId());
        score.setScore(request.getScore());
        score.setCountry(request.getCountry());
        score.setTimestamp(LocalDateTime.now());

        Score saved = scoreRepository.save(score);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/top")
    public List<Score> getTopGlobal(@RequestParam Integer gameId) {
        return scoreRepository.findTop10ByGameIdOrderByScoreDesc(gameId);
    }

    @GetMapping("/top/country")
    public List<Score> getTopByCountry(@RequestParam Integer gameId,
                                       @RequestParam String country) {
        return scoreRepository.findTop10ByGameIdAndCountryOrderByScoreDesc(gameId, country);
    }

    public static class SubmitScoreRequest {
        private Long userId;
        private Integer gameId;
        private Integer score;
        private String country;

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public Integer getGameId() {
            return gameId;
        }

        public void setGameId(Integer gameId) {
            this.gameId = gameId;
        }

        public Integer getScore() {
            return score;
        }

        public void setScore(Integer score) {
            this.score = score;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }
    }
}
