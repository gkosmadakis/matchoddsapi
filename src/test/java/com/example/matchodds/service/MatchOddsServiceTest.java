package com.example.matchodds.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.matchodds.application.dto.MatchOddsRequestDTO;
import com.example.matchodds.application.dto.MatchOddsResponseDTO;
import com.example.matchodds.application.dto.MatchRequestDTO;
import com.example.matchodds.application.service.MatchOddsService;
import com.example.matchodds.application.service.MatchService;
import com.example.matchodds.domain.entity.Match;
import com.example.matchodds.domain.entity.MatchOdds;
import com.example.matchodds.domain.enums.Sport;
import com.example.matchodds.infrastructure.repository.MatchOddsRepository;
import com.example.matchodds.infrastructure.repository.MatchRepository;
import com.example.matchodds.presentation.exception.ResourceNotFoundException;

public class MatchOddsServiceTest {
	
	@Mock
	private MatchRepository matchRepository;
	
	@Mock
	private MatchOddsRepository matchOddsRepository;

	@InjectMocks
	private MatchOddsService matchOddsService;
	
	@InjectMocks
    private MatchService matchService;

	private MatchOdds matchOddsEntity;
	private Match matchEntity;
	private MatchOddsRequestDTO matchOddsRequest;
	private MatchRequestDTO matchRequest;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

	    matchOddsEntity = new MatchOdds();
	    matchOddsEntity.setId(1L);
	    matchOddsEntity.setSpecifier("X");
	    matchOddsEntity.setOdd(1.5);
	    
	    matchEntity = new Match();
        matchEntity.setId(1L);
        matchEntity.setDescription("Team A vs Team B");
        matchEntity.setMatchDate(LocalDate.of(2026, 2, 13));
        matchEntity.setMatchTime(LocalTime.of(15, 0));
        matchEntity.setTeamA("Team A");
        matchEntity.setTeamB("Team B");
        matchEntity.setSport(Sport.FOOTBALL);
        
        matchRequest = new MatchRequestDTO();
        matchRequest.setDescription("Team A vs Team B");
        matchRequest.setMatchDate(LocalDate.of(2026, 2, 13));
        matchRequest.setMatchTime(LocalTime.of(15, 0));
        matchRequest.setTeamA("Team A");
        matchRequest.setTeamB("Team B");
        matchRequest.setSport(Sport.FOOTBALL);
        
	    matchOddsEntity.setMatch(matchEntity);

	    matchOddsRequest = new MatchOddsRequestDTO();
	    matchOddsRequest.setSpecifier("X");
	    matchOddsRequest.setOdd(1.5);
	    matchOddsRequest.setMatchId(matchEntity.getId());
	}
	
	@Test
	void testCreateMatchOdd() {
		when(matchRepository.findById(1L)).thenReturn(Optional.of(matchEntity));
		when(matchOddsRepository.save(any(MatchOdds.class))).thenReturn(matchOddsEntity);

	    MatchOddsResponseDTO response = matchOddsService.create(matchOddsRequest);

	    assertNotNull(response);
	    assertEquals("X", response.getSpecifier());
	    verify(matchRepository, times(1)).findById(1L);
	    verify(matchOddsRepository, times(1)).save(any(MatchOdds.class));
	}
	
	@Test
	void testCreateMatchOddMatchNotFound() {
	    when(matchRepository.findById(1L)).thenReturn(Optional.empty());

	    assertThrows(ResourceNotFoundException.class,
	            () -> matchOddsService.create(matchOddsRequest));

	    verify(matchOddsRepository, never()).save(any());
	}


	@Test
	void testGetAllMatchOdds() {
		when(matchOddsRepository.findAll()).thenReturn(Collections.singletonList(matchOddsEntity));

		List<MatchOddsResponseDTO> matchOdds = matchOddsService.findAll();

	    assertEquals(1, matchOdds.size());
	    assertEquals("X", matchOdds.get(0).getSpecifier());
	    verify(matchOddsRepository, times(1)).findAll();
	}

	@Test
	void testGetMatchOddByIdFound() {
		when(matchOddsRepository.findById(1L)).thenReturn(Optional.of(matchOddsEntity));

	    MatchOddsResponseDTO response = matchOddsService.findById(1L);

	    assertNotNull(response);
	    assertEquals(1L, response.getId());
	}

	@Test
	void testGetMatchByIdNotFound() {
		when(matchOddsRepository.findById(1L)).thenReturn(Optional.empty());

	    assertThrows(ResourceNotFoundException.class, () -> matchOddsService.findById(1L));
	}

	@Test
	void testUpdateMatchOddSuccess() {
		when(matchOddsRepository.findById(1L)).thenReturn(Optional.of(matchOddsEntity));
	    when(matchOddsRepository.save(any(MatchOdds.class))).thenReturn(matchOddsEntity);

	    MatchOddsRequestDTO updatedRequest = new MatchOddsRequestDTO();
	    updatedRequest.setSpecifier("1");
	    updatedRequest.setOdd(2.0);

	    MatchOddsResponseDTO updated = matchOddsService.update(1L, updatedRequest);

	    assertEquals("1", updated.getSpecifier());
	    assertEquals(2.0, updated.getOdd());
	    verify(matchOddsRepository, times(1)).save(any(MatchOdds.class));
	}

	@Test
	void testUpdateMatchOddNotFound() {
		when(matchOddsRepository.findById(1L)).thenReturn(Optional.empty());

	    assertThrows(ResourceNotFoundException.class, () -> matchOddsService.update(1L, matchOddsRequest));
	}

	@Test
	void testDeleteMatchOddSuccess() {
		when(matchOddsRepository.existsById(1L)).thenReturn(true);
	    doNothing().when(matchOddsRepository).deleteById(1L);

	    matchOddsService.delete(1L);

	    verify(matchOddsRepository, times(1)).deleteById(1L);
	}

	@Test
	void testDeleteMatchOddNotFound() {
		when(matchOddsRepository.existsById(1L)).thenReturn(false);

	    assertThrows(ResourceNotFoundException.class, () -> matchOddsService.delete(1L));
	}
}
