/*
 *	Author: Michael U 
 I wanna get silksong but time is money and i have neither:( 
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
	int I = (int) (Math.random()*10);
	System.out.println(I); 
	//im the goat btw//
	int wantmin = 0;
	int wantmax = 101; //because its a value of 0-.9 repeating then 100 x .9999 would just be 99 so u have to add the 1//
	int want = (int) (Math.random() *(wantmax - wantmin)+ 1);
	System.out.println(want);

	double silkmax = 3.5;
	double silkmin = 2.5;
	double silksong = (Math.random() * (silkmax-silkmin) +2.5); 
	System.out.println(silksong);
	
	double nocashmin = 14;
	double nocashmax = 589;
	double nocash = (Math.random() * (nocashmax - nocashmin) + 14);
	System.out.println(nocash);
	System.out.println("I want silksong but time is money and I have neither");
	}
}