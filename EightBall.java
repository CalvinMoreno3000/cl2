import java.util.Random;
import java.util.Scanner;

public class EightBall{

	public static void main(String[] args){

		System.out.println("Enter your question.");

		Scanner scan = new Scanner(System.in);
		scan.next();
		scan.close();
		Random rand = new Random();
		int r = rand.nextInt(5);

		if( r == 0){
			System.out.println("As i see it, yes");
		} else if (r == 1){
			System.out.println("Signs point to yes.");
		} else if (r == 2){
			System.out.println("Reply hazy, try again.");
		} else if ( r == 3){
			System.out.println("Don't count on it.");
		} else if ( r == 4){
			System.out.println("Outlook not so good.");
		}

		/*System.out.println("As i see it, yes");
		System.out.println("Signs point to yes.");
		System.out.println("Reply hazy, try again.");
		System.out.println("Don't count on it.");
		System.out.println("Outlook not so good."); */

	}
}