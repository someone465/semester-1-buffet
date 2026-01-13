/*
 *	Author: michael U
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner brodie = new Scanner(System.in);
	System.out.println("sauce a number");
	int x = brodie.nextInt();
	System.out.println(" aighty bro sauce another number");
	int y = brodie.nextInt();
	System.out.println("yoski broski these are 5 random numbers generated in that range");
	double R1 = (int) (Math.random() *(y-x)+x);
	System.out.println(R1);
	double R2 = (int) (Math.random() * (y-x)+x);
	System.out.println(R2);
	double R3 = (int) (Math.random() * (y-x)+x);
	System.out.println(R3);
	double R4 = (int) (Math.random() * (y-x)+x);
	System.out.println(R4);
	double R5 = (int) (Math.random() * (y-x)+x);
	System.out.println(R5);
	}
}
