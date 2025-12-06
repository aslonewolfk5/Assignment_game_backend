package com.example.game_backend.controller;

import com.example.game_backend.entity.Player;
import com.example.game_backend.entity.PlayerProgress;
import com.example.game_backend.repository.PlayerProgressRepository;
import com.example.game_backend.repository.PlayerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private final PlayerRepository playerRepository;
    private final PlayerProgressRepository playerProgressRepository;

    public PlayerController(PlayerRepository playerRepository,
                            PlayerProgressRepository playerProgressRepository) {
        this.playerRepository = playerRepository;
        this.playerProgressRepository = playerProgressRepository;
    }

    @PostMapping("/register")
    public Player registerPlayer(@RequestBody RegisterPlayerRequest request) {
        Player player = new Player();
        player.setDeviceId(request.getDeviceId());
        player.setUsername(request.getUsername());
        player.setPlatform(request.getPlatform());
        player.setCreatedAt(LocalDateTime.now());

        return playerRepository.save(player);
    }

    @PostMapping("/progression")
    public ResponseEntity<PlayerProgress> saveProgress(@RequestBody PlayerProgressRequest request) {
        Optional<Player> playerOpt = playerRepository.findById(request.getUserId());
        if (!playerOpt.isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        PlayerProgress progress = new PlayerProgress();
        progress.setUser(playerOpt.get());
        progress.setLevel(request.getLevel());
        progress.setPlayerRank(request.getRank());
        progress.setGold(request.getGold());
        progress.setCash(request.getCash());
        progress.setGem(request.getGem());
        progress.setCountry(request.getCountry());
        progress.setLastActiveTime(LocalDateTime.now());

        PlayerProgress saved = playerProgressRepository.save(progress);
        return ResponseEntity.ok(saved);
    }

    public static class RegisterPlayerRequest {
        private String deviceId;
        private String username;
        private String platform;

        public String getDeviceId() {
            return deviceId;
        }

        public void setDeviceId(String deviceId) {
            this.deviceId = deviceId;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPlatform() {
            return platform;
        }

        public void setPlatform(String platform) {
            this.platform = platform;
        }
    }

    public static class PlayerProgressRequest {
        private Long userId;
        private Integer level;
        private Integer rank;
        private Integer gold;
        private Integer cash;
        private Integer gem;
        private String country;

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Integer getRank() {
            return rank;
        }

        public void setRank(Integer rank) {
            this.rank = rank;
        }

        public Integer getGold() {
            return gold;
        }

        public void setGold(Integer gold) {
            this.gold = gold;
        }

        public Integer getCash() {
            return cash;
        }

        public void setCash(Integer cash) {
            this.cash = cash;
        }

        public Integer getGem() {
            return gem;
        }

        public void setGem(Integer gem) {
            this.gem = gem;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }
    }
}
