/*
 *	Author:Michael U
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
	Scanner brodie = new Scanner(System.in);
	System.out.println(" enter a word");
	String word = brodie.nextLine();
	if (word.equals("turtle")){
	System.out.println("        ____________ ");
	System.out.println("      _/------------\\_      ");
	System.out.println("    /                 \\_   ___   ");
	System.out.println("   /  __      __        \\_/  0 \\");
	System.out.println("  /__/   \\___/   \\_______----/        ");
	System.out.println("     |   |    |   |      ");
	System.out.println("     |___3     ---3         ");
	}
	else if (word.equals("phone")){
	System.out.println(" ______________");
	System.out.println("[(______O_____)]");
	System.out.println("|              |");
	System.out.println("|0 (yo)        |");
	System.out.println("|        (hi) 9|");
	System.out.println("|0 (wyd?)      |");
	System.out.println("|    (coding) 9|");
	System.out.println("|0 (insane)    |");
	System.out.println("|              |");
	System.out.println("|              |");
	System.out.println("|______________|");
	System.out.println("|   (ikr    )  |");
	System.out.println("|  ----------  |");
	System.out.println("[______________]");
	System.out.println("");
	}
	else if(word.equals("face")){
	System.out.println(" ________________");
	System.out.println("|   _         _  |");
	System.out.println("|  | |   _   | | |");
	System.out.println("|   _   | |   -  |");
	System.out.println("|   \\     -      |");
	System.out.println("|    \\________   |");
	System.out.println("[________________]");
	}
	else{
		System.out.println("invalid input brochacho");
	}
	}
}
