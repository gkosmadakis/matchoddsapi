package com.example.matchodds.application.service;

import com.example.matchodds.application.dto.MatchRequestDTO;
import com.example.matchodds.application.dto.MatchResponseDTO;
import com.example.matchodds.application.mapper.MatchMapper;
import com.example.matchodds.domain.entity.Match;
import com.example.matchodds.infrastructure.repository.MatchRepository;
import com.example.matchodds.presentation.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Business logic layer for matches.
 */
@Service
public class MatchService {

    private final MatchRepository matchRepository;
    
    public MatchService(MatchRepository matchRepository) {
		super();
		this.matchRepository = matchRepository;
	}

	/**
     * Creates a new match.
     */
    public MatchResponseDTO create(MatchRequestDTO dto) {
        Match match = MatchMapper.toEntity(dto);
        return MatchMapper.toResponse(matchRepository.save(match));
    }
    
    /**
     * Updates an existing match.
     */
    public MatchResponseDTO update(Long id, MatchRequestDTO dto) {
        Match existing = matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found"));

        existing.setDescription(dto.getDescription());
        existing.setMatchDate(dto.getMatchDate());
        existing.setMatchTime(dto.getMatchTime());
        existing.setTeamA(dto.getTeamA());
        existing.setTeamB(dto.getTeamB());
        existing.setSport(dto.getSport());

        return MatchMapper.toResponse(matchRepository.save(existing));
    }


    /**
     * Returns all matches.
     */
    public List<MatchResponseDTO> findAll() {
        return matchRepository.findAll()
                .stream()
                .map(MatchMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Returns match by ID.
     */
    public MatchResponseDTO findById(Long id) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found"));
        return MatchMapper.toResponse(match);
    }

    /**
     * Deletes a match.
     */
    public void delete(Long id) {
        if (!matchRepository.existsById(id))
            throw new ResourceNotFoundException("Match not found");

        matchRepository.deleteById(id);
    }
}

