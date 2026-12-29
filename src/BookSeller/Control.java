package BookSeller;
import java.util.*;
public class Control {
	static Books b1 = new Books();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("WELCOME TO THE JAWAN BOOK STORE");
		minu();
		
	} // main method
	
	public static void minu() {
		Scanner input = new Scanner(System.in);
		
		System.out.println("1) add new books"+ "\n2) search a book"+ "\n3) sell a book");
		System.out.print("Enter to: ");
		int minu = input.nextInt();
		
		if(minu == 1) {
			System.out.print("How many books do you want to add? ");
			int addAmount = input.nextInt();
			b1.cBook(addAmount);
		}
		if(minu == 2) {
			b1.search();
		}
		if(minu == 3) {
			b1.sell();
		}
	}

}
