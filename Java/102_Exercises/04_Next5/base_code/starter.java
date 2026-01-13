/*
 *	Author:Michael U
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("put in any intiger"); //5 int after//
	int Silksong = sc.nextInt();
	System.out.println("this is the next 5 ints after it");
	System.out.print(Silksong + 1);
	System.out.print("," + (Silksong + 2));
	System.out.print("," + (Silksong + 3));
	System.out.print("," + (Silksong + 4));
	System.out.println("," + (Silksong + 5));
	
	System.out.println("Heres the multiples of "+ Silksong); //type shiiiiii//
	System.out.print("," + (Silksong *2));
	System.out.print("," + (Silksong *3));
	System.out.print("," + (Silksong *4));
	System.out.print("," + (Silksong *5));
	System.out.println("," + (Silksong *6));
	
	double SilksongD = (double) (Silksong);
	System.out.println("heres" + Silksong + " divided by 100!");
	System.out.println(SilksongD/100);
	System.out.println("this is it divided by 10");
	System.out.println(SilksongD/10);
	}
}
