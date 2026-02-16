package com.example.matchodds.infrastructure.repository;
import com.example.matchodds.domain.entity.MatchOdds;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchOddsRepository extends JpaRepository<MatchOdds, Long> {}