/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import pkg.*;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
        Scanner brodie = new Scanner(System.in);
        System.out.println("yo, can you find my gecko his name's james and he likes to hide.");
        System.out.println("");
        System.out.println("                         )/_\n" + //
                        "               _.--..---\"-,--c_\n" + //
                        "          \\L..'           ._O__)_\n" + //
                        "  ,-.     _.+  _  \\..--( /           \n" + //
                        "    `\\.-''__.-' \\ (     \\_      \n" + //
                        "      `'''       `\\__   /\\\n" + //
                        "                  ')");
        String tree = "tree";
        String bush = "bush";
        String hole = "hole";
        System.out.println("which one do you thin khes in?");
        System.out.println("tree    bush    hole");
        String guess = brodie.nextLine();
	if (guess.equals(tree)){
        System.out.println("*james runs out of the bush and down the hole");
    }


}
}

