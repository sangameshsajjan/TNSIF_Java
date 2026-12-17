package org.tnsif.cg.c2tc.static_keyword_demonstration;


class LudoApp
{
	static int maxPlayers;
	static int tokensPerPlayer;
	static int playerscount;
	String playerName;
	
	//static block
	static
	{
		maxPlayers=4;
		tokensPerPlayer=4;
		playerscount = 0;
		System.out.println("Static block : Ludo rules loaded");
		System.out.println("-----------");
	}
	LudoApp(String playerName)
	{
		if(playerscount<=maxPlayers) {
			this.playerName=playerName;
			System.out.println("Constructor :"+ playerName +" joined");
			playerscount++;
			if(playerscount>4)
				playerscount=0;
		}
		
	}
	void showPlayer()
	{
		
		System.out.println(playerName +" has "+tokensPerPlayer +" tokens");
		
	}
}

public class StaticOnBlock {

	public static void main(String[] args) {
		LudoApp ludo1=new LudoApp("Ravi");
		ludo1.showPlayer();
		System.out.println("-----------");
		
		LudoApp ludo2=new LudoApp("Meena");
		ludo2.showPlayer();
		System.out.println("-----------");
		
		System.out.println("Max players allowed :"+LudoApp.maxPlayers);
		System.out.println("Remaining players : "+(LudoApp.maxPlayers-LudoApp.playerscount));
	}

}
