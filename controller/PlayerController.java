package com.player.controller;

import java.util.List;
import java.util.Scanner;


import com.player.exceptions.PlayerNotFoundException;
import com.player.model.Player;
import com.player.service.PlayerService;
import com.player.service.PlayerServiceImpl;

public class PlayerController {
	public static void main(String[] args) {
	PlayerService ps=new PlayerServiceImpl();
	
	
	Scanner sc=new Scanner(System.in);
	int n;
	
	do {
	System.out.println("1. Add Player");
	System.out.println("2. Get All Players");
	System.out.println("3. Find Player By JersyNo");
	System.out.println("4. Runs Scored By JersyNo");
	System.out.println("5. Wickets Taken By JersyNo");
	System.out.println("6. Leading Scorer");
	System.out.println("7. Leading Wicket Taker");
	System.out.println("8. Batting Average");
	System.out.println("9. Bowling Average");
	System.out.println("10. Delete");
	System.out.println("11. Update");
	System.out.println("12. Exit");
	System.out.println("Enter Your Choice :");
	 n=sc.nextInt();
	 if(n==12) {
		 System.out.println("Exited");
		 break;
	 }
	 
	  
	 
	 switch(n) {
	 case 1:
		 System.out.println("Enter Jersy No :");
		 int jno=sc.nextInt();
		 sc.nextLine();
		 System.out.println("Enter Player Name :");
		 String pname=sc.nextLine();
		 System.out.println("Enter  matches played :");
	     int mp=sc.nextInt();
		 System.out.println("Enter Runs Scored :");
		 int runs=sc.nextInt();
		 System.out.println("Enter Dismissed :");
		 int dis=sc.nextInt();
		 System.out.println("Enter Wickets Taken :");
		 int wt=sc.nextInt();
		 System.out.println("Enter Runs conceeded :");
		 int rs=sc.nextInt();
		 
		 Player pp=new Player(jno,pname,mp,runs,dis,wt,rs);
		 ps.addPlayer(pp);
		 break;
	
	 case 2:
		 List<Player>playerList=ps.getAllPlayers();
		 for(Player p:playerList) {
			 System.out.println(p);
		 }
		 if(playerList.size()==0) {
			 System.out.println("No Players In Data Base.");
		 }
		 break;
		 
	 case 3:
		 System.out.println("Enter the id of The Player to Find :");
		 int fid=sc.nextInt();
		 try {
			System.out.println(ps.getPlayerByJersyNo(fid));
		} catch (PlayerNotFoundException e1) {
			
			e1.printStackTrace();
		}
		break;
	 case 11:
		 System.out.println("Enter Jersy No :");
		 int ujno=sc.nextInt();
		 sc.nextLine();
		 System.out.println("Enter Player Name :");
		 String upname=sc.nextLine();
		 System.out.println("Enter  matches played :");
	     int ump=sc.nextInt();
		 System.out.println("Enter Runs Scored :");
		 int uruns=sc.nextInt();
		 System.out.println("Enter Dismissed :");
		 int udis=sc.nextInt();
		 System.out.println("Enter Wickets Taken :");
		 int uwt=sc.nextInt();
		 System.out.println("Enter Runs Conceeded :");
		 int urs=sc.nextInt();
		 
		
		 Player upp=new Player(ujno,upname,ump,uruns,udis,uwt,urs);
		 try {
			ps.updatePlayer(upp);
		} catch (PlayerNotFoundException e1) {
			
			e1.printStackTrace();
		}
		break;
		 
	 case 4:
		 System.out.println("Enter Player Jersy No  To get Runs :");
		 int did=sc.nextInt();
		 try {
			System.out.println(ps.runsScored(did));
		} catch (PlayerNotFoundException e1) {
			
			e1.printStackTrace();
		}
		 break;
	 case 5:
		 System.out.println("Enter Player Jersy No  To get wickets :");
		 int wid=sc.nextInt();
		 try {
			 System.out.println(ps.wicketsTaken(wid));
			
		} catch (PlayerNotFoundException e1) {
			
			e1.printStackTrace();
		}
		 break;
	 case 6:
		 System.out.println("LeadingScorer :"+ps.LeadingScorer());
		 break;
	 case 7:
		 System.out.println("LeadingWicketTaker :"+ps.LeadingWicketTaker());
		 break;
	 case 8:
		 
		 System.out.println("Enter Player Jersy No  To Batting Average :");
		 int no=sc.nextInt();
		 
		 try {
				System.out.println(ps.BattingAve(no));
			} catch (PlayerNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 break;
	 case 9:
		 System.out.println("Enter Player Jersy No  To Bowling Average :");
		 int bno=sc.nextInt();
		 try {
				System.out.println(ps.BowlingAve(bno));
			} catch (PlayerNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println();
			break;
	 case 10:
		 System.out.println("Enter Player Jersy No  To Delete :");
		 int dno=sc.nextInt();
		 try {
				ps.deletePlayer(dno);
			} catch (PlayerNotFoundException e) {
				
				e.printStackTrace();
			}
		 	break;
	default:
		System.out.println("Enter Correct choice.");
		 
	 }
}while(n!=12);
	
sc.close();
	

	}
}
