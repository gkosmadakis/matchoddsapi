package com.example.matchodds.presentation.controller;

import com.example.matchodds.application.dto.MatchOddsRequestDTO;
import com.example.matchodds.application.dto.MatchOddsResponseDTO;
import com.example.matchodds.application.service.MatchOddsService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for MatchOdds.
 */
@RestController
@RequestMapping("/api/odds")
public class MatchOddsController {

    private final MatchOddsService oddsService;
    
    public MatchOddsController(MatchOddsService oddsService) {
        this.oddsService = oddsService;
    }

    @Operation(summary = "Create new odds")
    @PostMapping
    public MatchOddsResponseDTO create(@Valid @RequestBody MatchOddsRequestDTO dto) {
        return oddsService.create(dto);
    }

    @Operation(summary = "Update odds")
    @PutMapping("/{id}")
    public MatchOddsResponseDTO update(
    		@PathVariable Long id,
    		@Valid @RequestBody MatchOddsRequestDTO dto) {
    	
    	return oddsService.update(id, dto);
    }

    @Operation(summary = "Get all odds")
    @GetMapping
    public List<MatchOddsResponseDTO> getAll() {
        return oddsService.findAll();
    }
    
    @Operation(summary = "Get odd by ID")
    @GetMapping("/{id}")
    public MatchOddsResponseDTO getById(@PathVariable Long id) {
        return oddsService.findById(id);
    }

    @Operation(summary = "Delete odd")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        oddsService.delete(id);
    }
}

