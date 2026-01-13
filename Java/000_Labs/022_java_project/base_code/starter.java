import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	System.out.println("yo you have 100$ to spend in a slot machine");
	int totalcash = 100;
	Scanner brodie = new Scanner(System.in);
	System.out.println("the rules go as follows:");
	System.out.println("1. slot machine will roll 3 numbers, if 2 numbers are the same, your money will be doubled");
	System.out.println("2. if 3 numbers are the same you HIT THE JACKPOT and 3x ur money");
	System.out.println("3. if none of them are the same then you lose your wagered money");
	System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
while (true){
	System.out.println("would you like to run the slots? (Y/N)");
	String play = brodie.nextLine();

		if (play.equalsIgnoreCase("yes") || play.equalsIgnoreCase("y")){ //owen R help
			
			System.out.println("cool how much you wanna wager?");
			int wager = brodie.nextInt();
			brodie.nextLine();
			
			if (wager <=totalcash){
				int rand1 = ((int)(Math.random()*9+1));
				int rand2 = ((int)(Math.random()*9+1));
				int rand3 = ((int)(Math.random()*9+1));
				System.out.println("___________");
				System.out.println("|"+(rand1)+" | "+(rand2)+" | "+(rand3+"|"));
				System.out.println("-----------");
				if (rand1 == rand2 || rand1 == rand3 || rand2 == rand3){
					totalcash = totalcash +(wager*2);
					System.out.println("WOAH YOU JUST DOUBLED YOUR MONEY: total = "+totalcash);
					
				}
				else if(rand1 == rand2 && rand1==rand3){
					totalcash = totalcash+(wager*3);
					System.out.println("HOLY GUACAMOLE YOU JUST HIT BIG: total = " +totalcash);
					
				}
				else{
					totalcash = totalcash-wager;
					System.out.println("sorry dude you lose your wager: total = "+totalcash);
					
					if (totalcash==0){
						System.out.println("brokie");
						break;
					}
				}
				
			}
			else{
				System.out.println("you dont got that cash ur total is "+totalcash);
				System.out.println("whats ur next wager? (remember ur total is "+totalcash+"$)");
				wager = brodie.nextInt();
				brodie.nextLine();

				int rand1 = ((int)(Math.random()*9+1));
				int rand2 = ((int)(Math.random()*9+1));
				int rand3 = ((int)(Math.random()*9+1));
				System.out.println("___________");
				System.out.println("|"+(rand1)+" | "+(rand2)+" | "+(rand3+"|"));
				System.out.println("-----------");
				if (rand1 == rand2 || rand1 == rand3 || rand2 == rand3){
					totalcash = totalcash +(wager*2);
					System.out.println("WOAH YOU JUST DOUBLED YOUR MONEY: total = "+totalcash);
					
				}
				else if(rand1 == rand2 && rand1==rand3){
					totalcash = totalcash+(wager*3);
					System.out.println("HOLY GUACAMOLE YOU JUST HIT BIG: total = " +totalcash);
					
				}
				else{
					totalcash = totalcash-wager;
					System.out.println("sorry dude you lose your wager: total = "+totalcash);
					
					if (totalcash==0){
						System.out.println("brokie");
						break;
					}
				}
			}
		

		} // end of starting if//
		else if (play.equalsIgnoreCase("no")|| play.equalsIgnoreCase("n")){ //owen R help
			System.out.println("ok then bye bye *you leave with your "+totalcash+" intact and dignity still there*");
			break;
		}
		else{
			System.out.println("ok then, I didn't want you to play tha game anyway 🤬, *you leave with "+totalcash+" intact" );
			break;
		}
		
		// end of loop//
	}
	}
	


}
	

