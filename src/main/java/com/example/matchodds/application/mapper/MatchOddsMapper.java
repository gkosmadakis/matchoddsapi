package com.example.matchodds.application.mapper;

import com.example.matchodds.application.dto.*;
import com.example.matchodds.domain.entity.*;

public class MatchOddsMapper {
	
	public static MatchOddsResponseDTO toResponse(MatchOdds odds) {
	    MatchOddsResponseDTO dto = new MatchOddsResponseDTO();
	    dto.setId(odds.getId());
	    dto.setSpecifier(odds.getSpecifier());
	    dto.setOdd(odds.getOdd());
	    dto.setMatchId(odds.getMatch().getId());
	    return dto;
	}

}
