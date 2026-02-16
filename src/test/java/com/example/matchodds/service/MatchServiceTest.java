package com.example.matchodds.service;

import com.example.matchodds.application.dto.MatchRequestDTO;
import com.example.matchodds.application.dto.MatchResponseDTO;
import com.example.matchodds.application.service.MatchService;
import com.example.matchodds.domain.entity.Match;
import com.example.matchodds.domain.enums.Sport;
import com.example.matchodds.infrastructure.repository.MatchRepository;
import com.example.matchodds.presentation.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MatchServiceTest {

    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private MatchService matchService;

    private Match matchEntity;
    private MatchRequestDTO matchRequest;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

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
    }

    @Test
    void testCreateMatch() {
        when(matchRepository.save(any(Match.class))).thenReturn(matchEntity);

        MatchResponseDTO response = matchService.create(matchRequest);

        assertNotNull(response);
        assertEquals("Team A vs Team B", response.getDescription());
        verify(matchRepository, times(1)).save(any(Match.class));
    }

    @Test
    void testGetAllMatches() {
        when(matchRepository.findAll()).thenReturn(Collections.singletonList(matchEntity));

        List<MatchResponseDTO> matches = matchService.findAll();

        assertEquals(1, matches.size());
        assertEquals("Team A vs Team B", matches.get(0).getDescription());
        verify(matchRepository, times(1)).findAll();
    }

    @Test
    void testGetMatchByIdFound() {
        when(matchRepository.findById(1L)).thenReturn(Optional.of(matchEntity));

        MatchResponseDTO response = matchService.findById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
    }

    @Test
    void testGetMatchByIdNotFound() {
        when(matchRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> matchService.findById(1L));
    }

    @Test
    void testUpdateMatchSuccess() {
        when(matchRepository.findById(1L)).thenReturn(Optional.of(matchEntity));
        when(matchRepository.save(any(Match.class))).thenReturn(matchEntity);

        MatchRequestDTO updatedRequest = new MatchRequestDTO();
        updatedRequest.setDescription("Updated Match");
        updatedRequest.setMatchDate(LocalDate.of(2026, 2, 14));
        updatedRequest.setMatchTime(LocalTime.of(16, 0));
        updatedRequest.setTeamA("Team X");
        updatedRequest.setTeamB("Team Y");
        updatedRequest.setSport(Sport.BASKETBALL);

        MatchResponseDTO updated = matchService.update(1L, updatedRequest);

        assertEquals("Updated Match", updated.getDescription());
        assertEquals(Sport.BASKETBALL, updated.getSport());
        verify(matchRepository, times(1)).save(any(Match.class));
    }

    @Test
    void testUpdateMatchNotFound() {
        when(matchRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> matchService.update(1L, matchRequest));
    }

    @Test
    void testDeleteMatchSuccess() {
        when(matchRepository.existsById(1L)).thenReturn(true);
        doNothing().when(matchRepository).deleteById(1L);

        matchService.delete(1L);

        verify(matchRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteMatchNotFound() {
        when(matchRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> matchService.delete(1L));
    }
}
