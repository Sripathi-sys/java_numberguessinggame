package number;
import java.util.Scanner;

public class numbergame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		
		int number = 1 + (int)(100* Math.random());
		
		
		int k=5;
		
		System.out.println("A number is chosen between 1 to 100");
		
		System.out.println("You have only " +k +"attempts to guess the correct number");
		
		//loop
		
		for (int i=0;i<k;i++)
		{
			System.out.println("eNTER YOUR GUESS:");
			int guess = sc.nextInt();
			
			
			if(guess == number) {
				System.out.println("congrats, your guess is correct");
				sc.close();
				
				return;
			}
			
			else if(guess<number) {
				System.out.println("the number is greater than "+guess);
			}
			
			else {
				System.out.println("The number is smaller than "+guess);
			}
		}
		
		System.out.println("You exhaused alk attempts,the correct number was"+number);
		sc.close();
	}

}
