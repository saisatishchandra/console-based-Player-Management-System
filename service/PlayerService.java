package com.player.service;

import java.util.List;

import com.player.exceptions.PlayerNotFoundException;
import com.player.model.Player;



public interface PlayerService {
	
   public void addPlayer(Player p);
	
   public void updatePlayer(Player p)throws PlayerNotFoundException;
   
	public List<Player> getAllPlayers();
	
	public Player getPlayerByJersyNo(int no)throws PlayerNotFoundException;
	
	public int runsScored(int id)throws PlayerNotFoundException;
	
	public int wicketsTaken(int id)throws PlayerNotFoundException;
	
	public Player LeadingScorer() ;
	
	public Player LeadingWicketTaker();
	
	public double BattingAve(int id)throws PlayerNotFoundException;
	
	public double BowlingAve(int id)throws PlayerNotFoundException;
	
	public void deletePlayer(int id)throws PlayerNotFoundException;
	

}
