package com.player.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.player.exceptions.PlayerNotFoundException;
import com.player.model.Player;
import com.player.util.DBUtil;

public class PlayerDaoImpl implements PlayerDao {
	
	

	public void save(Player p) {
		String sql="INSERT INTO players (jerseyNo, name, matches, runsScored, dismissed, wicketsTaken, runsConceded)\r\n"
				+ "VALUES (?, ?, ?, ?, ?, ?, ?);";
			try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setInt(1,p.getJersyNo());
			ps.setString(2,p.getName());
			ps.setInt(3,p.getMatches());
			ps.setInt(4, p.getRunScored());
			ps.setInt(5,p.getDismissed());
			ps.setInt(6, p.getWicketsTaken());
			ps.setInt(7,p.getRunsConceeded());
			
			ps.executeUpdate();
			System.out.println("Employee saved :"+p);
			
		} catch (SQLException e) {
			
			System.out.println("save failed :"+e.getMessage());
		}
		
	}

	
	public List<Player> findAll() {
		String sql="select *from players";
		List<Player>players=new ArrayList<>();
	try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
		
	
		ResultSet rs= ps.executeQuery();
		
		while(rs.next()) {
			players.add(new Player(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getInt(6),rs.getInt(7)));
			
		}
	} catch (SQLException e) {
		
		System.out.println("save failed :"+e.getMessage());
	
	}
	return players;
	}

	
	public Player findById(int id) throws PlayerNotFoundException {
		String sql="select * from players where jerseyNo=?";
		Player obj=null;
		try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setInt(1, id);
			ResultSet rs= ps.executeQuery();
			
			while(rs.next()) {
				obj=new Player(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getInt(6),rs.getInt(7));
				
			}
		} catch (SQLException e) {
			
			System.out.println("save failed :"+e.getMessage());
		
		}
		
		return obj;
		
	}

	
	public int findRuns(int id) throws PlayerNotFoundException {
		String sql="select runsScored from players where jerseyNo=?";
		int res=0;
		try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
		
		ps.setInt(1,id);
		ResultSet rs= ps.executeQuery();
		if(rs.next()) {
		 res=rs.getInt(1);
	}
		else {
			throw new PlayerNotFoundException("Player with Jersy NO " + id + " not found.");
		}
		}
		catch(SQLException e) {
			System.out.println("save failed :"+e.getMessage());
		}
	return  res;
	}

	
	public int findwickets(int id) throws PlayerNotFoundException {
		String sql="select wicketsTaken from players where jerseyNo=?";
		
		int res=0;
		try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
		
		ps.setInt(1,id);
		ResultSet rs= ps.executeQuery();
		if(rs.next()) {
			res=rs.getInt(1);
	}
		else {
			throw new PlayerNotFoundException("Player with Jersy NO " + id + " not found.");
		}
		}
		catch(SQLException e) {
			System.out.println("save failed :"+e.getMessage());
		}
	return res;
	}

	
	public Player findMostRuns() {
		String sql = "SELECT * FROM players WHERE jerseyNo = (SELECT jerseyNo FROM players WHERE runsScored = (SELECT MAX(runsScored) FROM players));";
		Player obj=null;
		
		try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
		
		
		ResultSet rs= ps.executeQuery();
		if(rs.next()) {
			obj=new Player(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getInt(6),rs.getInt(7));
	     }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return obj;
	
	}

	
	public Player findMostWickets() {
		String sql = "SELECT * FROM players WHERE jerseyNo = (SELECT jerseyNo FROM players WHERE wicketsTaken = (SELECT MAX(wicketsTaken) FROM players));";
		Player obj=null;
		
		try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
		
		
		ResultSet rs= ps.executeQuery();
		if(rs.next()) {
			obj=new Player(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getInt(6),rs.getInt(7));
	}
		
		}
		catch(SQLException e) {
			System.out.println("save failed :"+e.getMessage());
		}
	return  obj;
		
	}

	
	public double findBattingAve(int id) throws PlayerNotFoundException {
		
		String sql="select runsScored,dismissed from players where jerseyNo=?";
		double ave=0;
		try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setInt(1,id);
			ResultSet rs= ps.executeQuery();
			if(rs.next()) {
				int aa=rs.getInt(1);
				int bb=rs.getInt(2);
				ave=aa/(double)bb;
		}
		else {
			 throw new PlayerNotFoundException("Player with Jersy No: "+id+" is not in Squad");
		}
		}
			
			catch(SQLException e) {
				System.out.println("save failed :"+e.getMessage());
			}
		
				return ave;
				
		
		
		
	}

	
	public double findBowlingAve(int id) throws PlayerNotFoundException {
		
				double ave=0;
				String sql="select runsConceded,wicketsTaken from players where jerseyNo=?";
				try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
					
					ps.setInt(1,id);
					ResultSet rs= ps.executeQuery();
					if(rs.next()) {
						int aa=rs.getInt(1);
						int bb=rs.getInt(2);
						ave=aa/(double)bb;
				}
				else {
					 throw new PlayerNotFoundException("Player with Jersy No: "+id+" is not in Squad");
				}
				}
					
					catch(SQLException e) {
						System.out.println("Error :"+e.getMessage());
					}
				
						return ave;

			
	}

	
	public void delete(int id) throws PlayerNotFoundException {
		String sql="delete from players where jerseyNo=?";
		try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setInt(1,id);
			int rs= ps.executeUpdate();
			if(rs==1) {
				System.out.println("Deleted SuccessFully");
		}
		else {
			 throw new PlayerNotFoundException("Player with jersey No: "+id+" is not in Squad");
		}
		}
			
			catch(SQLException e) {
				System.out.println("Delete failed :"+e.getMessage());
			}
		
		
	}


	@Override
	public void edit(Player p) throws PlayerNotFoundException {
		String sql="update players  set name=?, matches=?, runsScored=?, dismissed=?, wicketsTaken=?, runsConceded=? where jerseyNo=?";
				
			try(Connection con=DBUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
			
			
			ps.setString(1,p.getName());
			ps.setInt(2,p.getMatches());
			ps.setInt(3, p.getRunScored());
			ps.setInt(4,p.getDismissed());
			ps.setInt(5, p.getWicketsTaken());
			ps.setInt(6,p.getRunsConceeded());
			ps.setInt(7,p.getJersyNo());
			
			ps.executeUpdate();
			System.out.println("Player Updated:"+p);
			
		} catch (SQLException e) {
			
			System.out.println("Update failed :"+e.getMessage());
		}
		
	}

	
}
