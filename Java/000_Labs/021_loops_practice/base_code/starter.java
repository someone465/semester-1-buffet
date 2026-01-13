/*
 *	Author:  Michael U
 *  Date: 10/9/25
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
		Scanner brodie= new Scanner(System.in);
		int rand = ((int)(Math.random()*(1000-1)+1));
		System.out.println("sauce a number from 1-1000 and ill tell u if ur right");
		System.out.println(rand); //testing purposes (if you wanna see what the number is)//
		int guess = brodie.nextInt();
		
		while (true){
			if (guess == rand){
				System.out.println("nice job you guessed it, it was "+(rand));
				break;
			}
			else if (guess > rand){
				System.out.println("ur too high go lower");
				guess = brodie.nextInt();
			}
			else if (guess<rand){
				System.out.println("too low go higher");
				guess = brodie.nextInt();
			}
			
		}
		



		
	}
}
