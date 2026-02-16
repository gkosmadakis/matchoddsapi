package com.example.matchodds.infrastructure.repository;
import com.example.matchodds.domain.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<Match, Long> {}