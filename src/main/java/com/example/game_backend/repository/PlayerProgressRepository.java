package com.example.game_backend.repository;

import com.example.game_backend.entity.PlayerProgress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerProgressRepository extends JpaRepository<PlayerProgress, Long> {
}
