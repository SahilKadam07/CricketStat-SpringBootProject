package com.cricstat.odi_stat.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="playerstat")
public class ScoreData {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int batterPosition;
	private String batterName;
	private String batterType;
	private double batterMatches;
	private long batterRuns;
	private double batterCentury;
	private String playerType;
	
	public ScoreData() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ScoreData(int batterPosition, String batterName, String batterType, double batterMatches, long batterRuns,
			double batterCentury, String playerType) {
		super();
		this.batterPosition = batterPosition;
		this.batterName = batterName;
		this.batterType = batterType;
		this.batterMatches = batterMatches;
		this.batterRuns = batterRuns;
		this.batterCentury = batterCentury;
		this.playerType = playerType;
	}

	public int getBatterPosition() {
		return batterPosition;
	}

	public void setBatterPosition(int batterPosition) {
		this.batterPosition = batterPosition;
	}

	public String getBatterName() {
		return batterName;
	}

	public void setBatterName(String batterName) {
		this.batterName = batterName;
	}

	public String getBatterType() {
		return batterType;
	}

	public void setBatterType(String batterType) {
		this.batterType = batterType;
	}

	public double getBatterMatches() {
		return batterMatches;
	}

	public void setBatterMatches(double batterMatches) {
		this.batterMatches = batterMatches;
	}

	public long getBatterRuns() {
		return batterRuns;
	}

	public void setBatterRuns(long batterRuns) {
		this.batterRuns = batterRuns;
	}

	public double getBatterCentury() {
		return batterCentury;
	}

	public void setBatterCentury(double batterCentury) {
		this.batterCentury = batterCentury;
	}

	public String getPlayerType() {
		return playerType;
	}

	public void setPlayerType(String playerType) {
		this.playerType = playerType;
	}

	@Override
	public String toString() {
		return "ScoreData [batterPosition=" + batterPosition + ", batterName=" + batterName + ", batterType="
				+ batterType + ", batterMatches=" + batterMatches + ", batterRuns=" + batterRuns + ", batterCentury="
				+ batterCentury + ", playerType=" + playerType + "]";
	}

	

	


}
