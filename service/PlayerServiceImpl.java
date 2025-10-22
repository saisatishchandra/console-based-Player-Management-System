package com.player.service;

import java.util.List;

import com.player.dao.PlayerDao;
import com.player.dao.PlayerDaoImpl;
import com.player.exceptions.PlayerNotFoundException;
import com.player.model.Player;

public class PlayerServiceImpl implements PlayerService {
	
	PlayerDao pd=new PlayerDaoImpl();

	public void addPlayer(Player p) {
		pd.save(p);
		
	}

	
	public List<Player> getAllPlayers() {
		return pd.findAll();
	}

	
	public Player getPlayerByJersyNo(int no) throws PlayerNotFoundException {
		
		return pd.findById(no);
	}


	public int runsScored(int id) throws PlayerNotFoundException {
		
		return pd.findRuns(id);
	}

	
	public int wicketsTaken(int id) throws PlayerNotFoundException {
		
		return pd.findwickets(id);
	}

	
	public Player LeadingScorer()   {
		
		return pd.findMostRuns();
	}

	
	public Player LeadingWicketTaker() {
		
		return pd.findMostWickets();
	}

	
	public double BattingAve(int id) throws PlayerNotFoundException {
		
		return pd.findBattingAve(id);
	}


	public double BowlingAve(int id) throws PlayerNotFoundException {
		
		return pd.findBowlingAve(id);
	}


	public void deletePlayer(int id) throws PlayerNotFoundException {
		pd.delete(id);
		
	}


	@Override
	public void updatePlayer(Player p) throws PlayerNotFoundException {
		pd.edit(p);
		
	}


}
