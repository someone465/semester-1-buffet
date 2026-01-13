/*
 *	Author:  Michael U
 *  Date: 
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

	String type = brodie.nextLine();
	if (type.equals("wizzard") || type.equals("Wizzard"))
	{
		System.out.println("wizards are awesome dude");
	}
	else if (type.equals("warrior") ||type.equals( "Warrior"))
	{
		System.out.println("dude, I love warriors theyre so cool!");
	}
	else if (type.equals ("rogue") || type .equals("Rogue"))
	{
		System.out.println("WOAH, rogues are so cool");
	}
	else
	{
		System.out.println("dude thats not what i asked");
	}
	}
}
