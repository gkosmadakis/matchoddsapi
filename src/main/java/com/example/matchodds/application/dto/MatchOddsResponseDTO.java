package com.example.matchodds.application.dto;


/**
 * DTO returned to API clients.
 */
public class MatchOddsResponseDTO {

    private Long id;
    private String specifier;
    private Double odd;
    private Long matchId;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
