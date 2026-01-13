/*
 *	Author:  Michael U
 *  Date: 
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
		Scanner brodie = new Scanner(System.in);
		System.out.println("whats ur name");
		String name = brodie.nextLine();
		System.out.println("how many times should I repeat it?");
		int count = brodie.nextInt();
		int times = 0; // i think im capable of thinking in the 4th dimension//
		while (true) { 
			if (count == times){
			break;
		}
		System.out.println(name);
		times = (times+1);
	}



		
	}
}
