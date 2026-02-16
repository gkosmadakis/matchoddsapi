package com.example.matchodds.domain.entity;
import jakarta.persistence.*;

@Entity
@Table(name="match_odds")
public class MatchOdds {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String specifier;
    private Double odd;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="match_id", nullable=false)
    private Match match;
    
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
	public Match getMatch() {
		return match;
	}
	public void setMatch(Match match) {
		this.match = match;
	}
    
    
}