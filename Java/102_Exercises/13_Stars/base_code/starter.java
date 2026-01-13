/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		System.out.println("yo how many stars you want?");
		Scanner brodie = new Scanner(System.in);
		int num = brodie.nextInt();
		int total = 0;
		int value = 0;
		while (value<num){
			while(total<value){
			System.out.print("*");
			total = total+1;
		
			}
		System.out.println();
		total =0;
		value = value+1;
		}
}
}

