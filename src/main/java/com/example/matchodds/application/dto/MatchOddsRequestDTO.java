package com.example.matchodds.application.dto;

import jakarta.validation.constraints.*;

/**
 * DTO used when creating/updating MatchOdds.
 */
public class MatchOddsRequestDTO {

    @NotBlank
    private String specifier;

    @NotNull
    @Positive
    private Double odd;

    @NotNull
    private Long matchId;

	public String getSpecifier() {
		return specifier;
	}

	public void setSpecifier(String specifier) {
		this.specifier = specifier;
	}

	public Double getOdd() {
		return odd;
	}

	public void setOdd(Double odd) {
		this.odd = odd;
	}

	public Long getMatchId() {
		return matchId;
	}

	public void setMatchId(Long matchId) {
		this.matchId = matchId;
	}
    
    
}

