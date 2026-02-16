package com.example.matchodds.presentation.controller;


import com.example.matchodds.application.dto.*;
import com.example.matchodds.application.service.MatchService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller exposing match CRUD endpoints.
 */
@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final MatchService matchService;
    
    public MatchController(MatchService matchService) {
		super();
		this.matchService = matchService;
	}

	@Operation(summary = "Create new match")
    @PostMapping
    public MatchResponseDTO create(@Valid @RequestBody MatchRequestDTO dto) {
        return matchService.create(dto);
    }
    
    @Operation(summary = "Update existing match")
    @PutMapping("/{id}")
    public MatchResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody MatchRequestDTO dto) {

        return matchService.update(id, dto);
    }

    @Operation(summary = "Get all matches")
    @GetMapping
    public List<MatchResponseDTO> getAll() {
        return matchService.findAll();
    }

    @Operation(summary = "Get match by ID")
    @GetMapping("/{id}")
    public MatchResponseDTO getById(@PathVariable Long id) {
        return matchService.findById(id);
    }

    @Operation(summary = "Delete match")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        matchService.delete(id);
    }
}

