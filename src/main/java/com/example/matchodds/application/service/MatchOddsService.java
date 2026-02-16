package com.example.matchodds.application.service;

import com.example.matchodds.application.dto.MatchOddsRequestDTO;
import com.example.matchodds.application.dto.MatchOddsResponseDTO;
import com.example.matchodds.application.mapper.MatchOddsMapper;
import com.example.matchodds.domain.entity.*;
import com.example.matchodds.infrastructure.repository.*;
import com.example.matchodds.presentation.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Business logic for MatchOdds.
 */
@Service
public class MatchOddsService {

    private final MatchOddsRepository oddsRepository;
    private final MatchRepository matchRepository;

    public MatchOddsService(MatchOddsRepository oddsRepository, MatchRepository matchRepository) {
		super();
		this.oddsRepository = oddsRepository;
		this.matchRepository = matchRepository;
	}

	/**
     * Create new odds for a match.
     */
    public MatchOddsResponseDTO create(MatchOddsRequestDTO dto) {
        // Find the parent match
        Match match = matchRepository.findById(dto.getMatchId())
                .orElseThrow(() -> new ResourceNotFoundException("Match not found"));

        // Create a new MatchOdds instance using no-arg constructor and setters
        MatchOdds odds = new MatchOdds();
        odds.setSpecifier(dto.getSpecifier());
        odds.setOdd(dto.getOdd());
        odds.setMatch(match);

        // Save to database and map to response DTO
        return MatchOddsMapper.toResponse(oddsRepository.save(odds));
    }


    /**
     * Get all odds.
     */
    public List<MatchOddsResponseDTO> findAll() {
        return oddsRepository.findAll()
                .stream()
                .map(MatchOddsMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Returns odd by ID.
     */
    public MatchOddsResponseDTO findById(Long id) {
        MatchOdds matchOdd = oddsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match Odd not found"));
        return MatchOddsMapper.toResponse(matchOdd);
    }

    /**
     * Update odds.
     */
    public MatchOddsResponseDTO update(Long id, MatchOddsRequestDTO dto) {
        MatchOdds existing = oddsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Odds not found"));

        existing.setSpecifier(dto.getSpecifier());
        existing.setOdd(dto.getOdd());

        return MatchOddsMapper.toResponse(oddsRepository.save(existing));
    }

    /**
     * Delete odds.
     */
    public void delete(Long id) {
        if (!oddsRepository.existsById(id))
            throw new ResourceNotFoundException("Odds not found");

        oddsRepository.deleteById(id);
    }
}

