/*
    Lecture note example - Input!!
*/
import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    System.out.println("🌭bob's hotdogs🌭");
    System.out.println("----------------------");
    System.out.println("we got turkey off the menu");
    System.out.println("1. Bob's mega DOG😱🌭😱 --- $$ 9.82 $$");
    System.out.println("2. Bob's alpha DooG!🤑🤑🌭🌭🤑🤑 --- $$ 10.99 $$");
    System.out.println("3. Bob's maybe Dog????? 🐕+🔪=🌭? --- $$ 3.23 $$");
    System.out.println("");
    
    System.out.println("who r u brodie");
    String name = sc.nextLine();
    System.out.println("how many mega dogs u want?");
    int mega = sc.nextInt();
    System.out.println("how many alpha dogs?");
    int alpha = sc.nextInt();
    System.out.println("aighty u maybe want a dog");
    int dog = sc.nextInt();
    
    double megaprice = mega * 9.82;
    double alphaprice = alpha * 10.99;
    double dogprice = dog * 3.23;
    System.out.print("yo sauce a tip please???? (in dollars)");
    double tip = sc.nextDouble();
    double totalprice = megaprice + alphaprice + dogprice + tip;
    
    System.out.println("its" + name + "'s reciept");
    System.out.println("-----------------------");
    System.out.println(mega + "x mega dogs = " + megaprice);
    System.out.println(alpha + "x alpha dogs = " + alphaprice);
    System.out.println(dog + "x maybe dogs = " + dogprice);
    System.out.println("------------------------");
    System.out.println("ur total is " + totalprice);
	}
}
