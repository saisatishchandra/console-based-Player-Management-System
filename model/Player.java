package com.player.model;

public class Player {


	
	private int jersyNo;
	private String name;
	private int matches;
	private int runScored;
	private int dismissed;
	private int wicketsTaken;
	private int runsConceeded;
	public Player(int jersyNo, String name, int matches, int runScored, int dismissed, int wicketsTaken,
			int runsConceeded) {
		super();
		this.jersyNo = jersyNo;
		this.name = name;
		this.matches = matches;
		this.runScored = runScored;
		this.dismissed = dismissed;
		this.wicketsTaken = wicketsTaken;
		this.runsConceeded = runsConceeded;
	}
	public int getJersyNo() {
		return jersyNo;
	}
	public void setJersyNo(int jersyNo) {
		this.jersyNo = jersyNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMatches() {
		return matches;
	}
	public void setMatches(int matches) {
		this.matches = matches;
	}
	public int getRunScored() {
		return runScored;
	}
	public void setRunScored(int runScored) {
		this.runScored = runScored;
	}
	public int getDismissed() {
		return dismissed;
	}
	public void setDismissed(int dismissed) {
		this.dismissed = dismissed;
	}
	public int getWicketsTaken() {
		return wicketsTaken;
	}
	public void setWicketsTaken(int wicketsTaken) {
		this.wicketsTaken = wicketsTaken;
	}
	public int getRunsConceeded() {
		return runsConceeded;
	}
	public void setRunsConceeded(int runsConceeded) {
		this.runsConceeded = runsConceeded;
	}
	@Override
	public String toString() {
		return "Player [jersyNo=" + jersyNo + ", name=" + name + ", matches=" + matches + ", runScored=" + runScored
				+ ", dismissed=" + dismissed + ", wicketsTaken=" + wicketsTaken + ", runsConceeded=" + runsConceeded
				+ "]";
	}
	
	
}
