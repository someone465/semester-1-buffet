/*
 *	Author:  Michael U
 *  Date: 
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
	System.out.println("sauce a number");
	Scanner sc = new Scanner(System.in);
	int x = sc.nextInt();

	System.out.println("gib another one");
	int y = sc.nextInt();

	System.out.println("i NEED another one por favor");
	int z = sc.nextInt();
	System.out.println("----------------------------");
// the boolean storage center//
	boolean xz = x>z;
	boolean xy = x>y;
	boolean zx = z>x;
	boolean zy = z>y;
	boolean yz = y>z;
	boolean yx = y>x;

	if (xz && xy)
	{
	System.out.println("yo "+(x)+ " is the largest one"); //x is greatest//
	}
	if (zx && zy)
	{
		System.out.println("so "+(z)+" is bigger than the others");
	}
	if (yz && yx)
	{
		System.out.println(y+" is just better");
	}
	//finding largest ^^//

	if (yx && zx)
	{ 
		System.out.println("dude, "+x+" is the lowest number");
	}
	if (xy && zy)
	{
		System.out.println(y+" is the smallest");
	}
	if (yz && xz)
	{
		System.out.println(z+ " is the underdog");
	}
	//almost did another set of booleans but figured that theyd mean the same thing//
	}
}
