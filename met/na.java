package met;

import java.util.Scanner;


public class na {

	public na() {
		
	}
	
	static void Na() {	
		Scanner input =new Scanner (System.in);
		int max=0;
		System.out.println("  calculate salary  in yaer  ");
		int number=input.nextInt();
	for(int i=1;i<number;i++) {
		if(number>max) {
			number=max;
		}
	}
	
	}
	
			

	public static void main(String[] args) {
		
		Na();
		
	}

}
