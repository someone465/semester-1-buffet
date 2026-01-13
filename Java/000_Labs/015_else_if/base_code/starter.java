/*
 *	Author:  Michael U
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner brodie = new Scanner(System.in);
	System.out.println("im thinking of a number from 1-1000");
	System.out.println("sauce your guess");
	int x = ((int)(Math.random()*999+1));
	int guess = brodie.nextInt();
	if (guess == x)
	{
		System.out.println("dude you might be telepathic");
	}
	else if (guess < x)
	{
		System.out.println("go higher");
		guess = brodie.nextInt();
		if (guess>x || guess<x)
		{
			System.out.println("wrong it was "+x);
		}
		else{
			System.out.println("YAY YOU GOT IT WOAH IT WAS "+x);
		}
	}
	else if (guess > x)
	{
		System.out.println("too high go low");
		guess = brodie.nextInt();
		if (guess>x || guess<x)
		{
			System.out.println("wrong it was "+x);
		}
		else{
			System.out.println("YAY YOU GOT IT WOAH IT WAS "+x);
		}
	}
	}
}
