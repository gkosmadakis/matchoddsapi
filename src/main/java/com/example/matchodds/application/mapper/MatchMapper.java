package com.example.matchodds.application.mapper;

import com.example.matchodds.application.dto.*;
import com.example.matchodds.domain.entity.Match;

/**
 * Maps between Match entity and DTOs.
 */
public class MatchMapper {

	public static Match toEntity(MatchRequestDTO dto) {
	    Match match = new Match(); 
	    match.setDescription(dto.getDescription());
	    match.setMatchDate(dto.getMatchDate());
	    match.setMatchTime(dto.getMatchTime());
	    match.setTeamA(dto.getTeamA());
	    match.setTeamB(dto.getTeamB());
	    match.setSport(dto.getSport());
	    return match;
	}

	public static MatchResponseDTO toResponse(Match match) {
	    MatchResponseDTO dto = new MatchResponseDTO(); 
	    dto.setId(match.getId());
	    dto.setDescription(match.getDescription());
	    dto.setMatchDate(match.getMatchDate());
	    dto.setMatchTime(match.getMatchTime());
	    dto.setTeamA(match.getTeamA());
	    dto.setTeamB(match.getTeamB());
	    dto.setSport(match.getSport());
	    return dto;
	}

}

