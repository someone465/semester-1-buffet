/*
 *	Author: Michael Uzunov
 *  Date: 09/22/2025
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner brodie = new Scanner(System.in);
	System.out.println("yo what u wanna be?"); //i love dnd//
	System.out.println("wizard");
	System.out.println("warrior");
	System.out.println("rogue");
	System.out.println("------------------");
	
	String Wiz = ("Wizzard");
	String wiz = ("wizard");
	String war = ("warrior");
	String War = ("Warrior");
	String rog = ("rogue");
	String Rog = ("Rogue");
	String type = brodie.nextLine();
	if (type .equals(wiz)||type .equals(Wiz))
	{
		System.out.println("wizards are awesome dude");
	}
	else if (type.equals(war) || type.equals(War))
	{
		System.out.println("dude, I love warriors theyre so cool!");
	}
	else if (type.equals (rog)||type.equals(Rog))
	{
		System.out.println("WOAH, rogues are so cool");
	}
	else
	{
		System.out.println("dude thats not what I asked, go again");
		type = brodie.nextLine();
		if (type.equals(wiz))
	{
		System.out.println("wizards are awesome dude");
	}
	else if (type.equals(war))
	{
		System.out.println("dude, I love warriors theyre so cool!");
	}
	else if (type.equals (rog))
	{
		System.out.println("WOAH, rogues are so cool");
	}
	else 
	{
		System.out.println(" your now a bridge troll, loser");
		type = "bridge troll";
	}

	}

	System.out.println("-------------------------");
	System.out.println("what u want ur name to be?");
	String name = brodie.nextLine();
	System.out.println("what kind of title do you want (thors, the troll)");
	String title = brodie.nextLine();
	System.out.println("ok then, "+name+" "+title+" a " +type);
	System.out.println("   ");
	System.out.println("   ");
	System.out.println("====================================");
	System.out.println("ok so now you get to use skill points, you have 20 total");
	System.out.println("Strength                          - 0/10");
	System.out.println("Dexterity (like agylity or speed) - 0/10");
	System.out.println("Intelligence (r u dumb?)          - 0/10");
	System.out.println("Charisma (rizzzzzz)               - 0/10");
	System.out.println("---------------------");
		System.out.println("   ");
		System.out.println("   ");
	int total = (20);
	System.out.println("how many points do you wanna put into strength (reccomended 5)");
	int strength = brodie.nextInt();
	if (strength<=10)
	{
		System.out.println("cool, you have " +(20-strength)+" points left over");
	}
	else if (strength>10)
	{
		System.out.println("please input something below 10 as its the max");
		strength = brodie.nextInt();
		if (strength<=10)
		{
		System.out.println("thanks brodie you have "+(20-strength)+" points left");
		}
		else if (strength>10)
		{
			System.out.println("so since u cant follow directions the stat is 2 now, you have 18 points left");
			strength = (2);
		}
		
	}
	System.out.println("Strength - "+(strength)+"/10");
	System.out.println("your total is "+(total-strength));
	System.out.println("--------------------------------------");
	System.out.println("   ");
	System.out.println("   ");
	System.out.println("how many for Dex?");
	int dex = brodie.nextInt();
	if (dex<=10)
	{
		System.out.println("cool ur dex is "+(dex)+"/10");
	}
	else if (dex>10)
	{
		System.out.println("sauce something below 10 and ur good (its the max)");
		dex = brodie.nextInt();
		if (dex<=10)
		{
			System.out.println("thanks brochacho ur dex stat is "+dex);
		}
		else if (dex>10)
		{
			dex = 2;
			System.out.println("ok dude since you did this ur dex is now 2");
		}
	}
	System.out.println("-------------------------------------");
	System.out.println("   ");
	System.out.println("   ");
	System.out.println("you now have " + (total-strength-dex));
	System.out.println("how many intelligence?");
	int intel = brodie.nextInt();
	if (intel<=10)
	{
		if (total - strength-dex>intel)
		{
			System.out.println("aighty brochacho you put "+ intel+"/10 into smart, you now have "+(total-intel-dex-strength)+" total points left");
		}
		else if (total-strength-dex<intel)
		{
			System.out.println("you dont have enough for that, choose a lower number or 0");
			intel = brodie.nextInt();
			if (total-strength-dex<intel) //dosnt run for some reasson (try strength 10, dex 10, and intel first 1 then intel seccond 2, to get back to where u were)//
			{
			System.out.println("your broke so its 0 now");
			intel = 0;
			}
		}
		else if (total-strength-dex==intel)
		{
			System.out.println("dude if you do this your gonna run out of points, are you sure? (yes or no)");
			String maybe = brodie.nextLine();
			String sure = "yes";
			String no = "no";
			if (maybe.equals(sure))
			{
				System.out.println("ok then, but your rizz is 0 now :(");
				int rizz = 0;
				System.out.println("++++++++++++++++++++++++++++");
				System.out.println("============================");
				System.out.println("you, " + name+" " +title+" a " + type+"have:");
				System.out.println(strength+" Strength points");
				System.out.println(dex + " dex points");
				System.out.println(intel+"intelligence points");
				System.out.println("and finally, you have"+rizz); // you dont get the emjois if you dont listen//
			}
		}
	}
	if (intel>10)
	{
		System.out.println("brodie you cant go over 10, go again this time go for less");
		intel = brodie.nextInt();
		if (intel>10)
		{
			System.out.println("dude ur annoying asl so ur just getting 0 smarts");
			intel = 0;
		}
		if (total - strength-dex>intel)
		{
			System.out.println("aighty brochacho you put "+ intel+"/10 into smart, you now have "+(total-intel-dex-strength)+" total points left");
		}
		else if (total-strength-dex<intel)
		{
			System.out.println("you dont have enough for that, choose a lower number or 0");
			intel = brodie.nextInt();
			if (total-strength-dex<intel) //dosnt run for some reasson (try strength 10, dex 10, and intel first 1 then intel seccond 2, to get back to where u were)//
			{
				System.out.println("your broke so its 0 now");
				intel = 0;
			}
		}
		else if (total-strength-dex==intel)
		{
			System.out.println("dude if you do this your gonna run out of points, are you sure? (yes or no)");
			String maybe = brodie.nextLine();
			String sure = "yes";
			String no = "no";
			if (maybe.equals(sure))
			{
				System.out.println("ok then, but your rizz is 0 now :(");
				int rizz = 0;
				System.out.println("👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑");
				System.out.println("ok, "+name+" "+title+" a " +type);
				System.out.println(" hope you have fun adventuring with your: ");
				System.out.println(strength+" Strength skill points 💪");
				System.out.println(dex+" dexterity 🏃");
				System.out.println(intel+" intelligence points 🧠");
				System.out.println("and finally, "+rizz+" charisma points 😘");
			}
		}
		
	}
	System.out.println("intelligence: "+intel);
	System.out.println("=================================================");
	System.out.println("   ");
	System.out.println("   ");
	System.out.println("u have a total of " + (total-strength-dex-intel)+" points left");
	System.out.println("now how much rizz do you want?");
	int rizz = brodie.nextInt();
	if (rizz<=10)
	{
		if (total - strength-dex-intel>rizz)
		{
			System.out.println("aighty brochacho you put "+ rizz+" into rizz, you now have "+(total-intel-dex-strength-rizz)+" total points left");
		}
		else if (total-strength-dex-intel<rizz)
		{
			System.out.println("you dont have enough for that, choose a lower number or 0");
			rizz = brodie.nextInt();
			if (total-strength-dex-intel<rizz)
			{
				System.out.println("ok so since you dont wanna follow directions, you get 0");
				rizz = 0;
			}
		}
	}

	if (rizz>10)
	{
		System.out.println("brodie you cant go over 10, go again this time go for less");
		rizz = brodie.nextInt();
		if (rizz>10)
		{
			System.out.println("dude ur annoying asl so ur just getting 0 rizz");
			rizz = 0;
		}
		if (total - strength-dex-intel>rizz)
		{
			System.out.println("aighty brochacho you put "+ rizz+" into rizz, you now have "+(total-intel-dex-strength-rizz)+" total points left");
		}
		else if (total-strength-dex-intel<rizz)
		{
			System.out.println("you dont have enough for that, choose a lower number or 0");
			rizz = brodie.nextInt();
			if (total-strength-dex-intel<rizz)
			{
				System.out.println("ok so since you dont wanna follow directions, you get 0");
				rizz = 0;
			}
		}

	}
	System.out.println("============================================================");
	if (total-dex-strength-rizz-intel>0)
	{
		System.out.println("🤬🤬🤬you have "+(total-dex-strength-intel-rizz)+" leftover, you cant spend these so if you wanted to you shouldve made better choises.🤬🤬🤬");
	}
	System.out.println("👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑👑");
	System.out.println("ok, "+name+" "+title+" a " +type);
	System.out.println(" hope you have fun adventuring with your: ");
	System.out.println(strength+" Strength skill points 💪");
	System.out.println(dex+" dexterity 🏃");
	System.out.println(intel+" intelligence points 🧠");
	System.out.println("and finally, "+rizz+" charisma points 😘");
	}
}
