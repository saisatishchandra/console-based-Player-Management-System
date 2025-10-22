package com.player.dao;

import java.util.List;

import com.player.exceptions.PlayerNotFoundException;
import com.player.model.Player;

public interface PlayerDao {
public void save(Player p);
	
	public List<Player> findAll();
	
	public void edit(Player p)throws PlayerNotFoundException;
	public Player findById(int id) throws PlayerNotFoundException;
	
	public int findRuns(int id)throws PlayerNotFoundException;
	
	public int findwickets(int id)throws PlayerNotFoundException;
	
	public Player findMostRuns();
	
	public Player findMostWickets();
	
	public double findBattingAve(int id)throws PlayerNotFoundException;
	
	public double findBowlingAve(int id)throws PlayerNotFoundException;
	
	public void delete(int id)throws PlayerNotFoundException;

}
