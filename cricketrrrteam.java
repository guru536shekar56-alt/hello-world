package com.basics;

public class cricketrrrteam {

	static String countryName;
	
	String playerName;
	int  jersyNo;
	
	public static void main(String[] args) {

		countryName = "India";
		
		cricketrrrteam d1 = new cricketrrrteam();
		d1.playerName = "msd";
		d1.jersyNo =  7;
		System.out.println(d1.playerName);
		System.out.println(d1.jersyNo);
		
		
		cricketrrrteam d2 = new cricketrrrteam();
		d2.playerName = "virat";
		d2.jersyNo =  18;
		System.out.println(d2.playerName);
		System.out.println(d2.jersyNo);
		
		cricketrrrteam d3 = new cricketrrrteam();
		d3.playerName = "kl";
		d3.jersyNo = 1;
		System.out.println("playerName: " + d3.playerName );
		System.out.println("jersyNo :" + d3.jersyNo);
		
	}

}
