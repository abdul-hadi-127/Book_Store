package BookSeller;
import java.util.*;
public class Books {
	Scanner input = new Scanner(System.in);
	
	int counter = 0;
	int amountOfBooks = 0;
	int bExist = 0;
	
	String[] allBooks = new String[100];
	int[] priceOfBook = new int[100];
	
	public void cBook(int tAmount) {
		String[] newBooks = new String[tAmount];
		
		int nCounter = 0;
		for(int a = amountOfBooks; a < amountOfBooks+tAmount; a++) {
			System.out.print("Type book's name: ");
			newBooks[nCounter] = input.next();
			System.out.print("Enter the book's price: ");
			priceOfBook[a] = input.nextInt();
			nCounter++;
		}
		
		if(counter != 0) {
		System.out.println("There were "+ amountOfBooks+ " books exist");
		bExist = amountOfBooks;
		}
		amountOfBooks = bExist+tAmount;
		int copy = 0;
		for(int c = bExist; c < amountOfBooks; c++) {
			allBooks[c] = newBooks[copy];
			copy++;
		}
			System.out.println("NEW BOOKS CAPTURED SUCCESSFULLY!");
			counter++;
			System.out.println("Enter 0 back to minu!");
			int backToMinu = input.nextInt();
			if(backToMinu == 0) {
				Control.minu();
			}
	}// newBook method

	public void search() {
		System.out.print("Type book's name: ");
		String nameOfBook = input.next();
		
		for(int s = 0; s < 100; s++) {
			if(nameOfBook.equalsIgnoreCase(allBooks[s])) {
				System.out.println("THE BOOK IS EXIST");
				break;
			}
			if(!nameOfBook.equalsIgnoreCase(allBooks[s]) && s == 99) {
				System.out.println("THE BOOK IS NOT EXIST");
			}
		}
		
		System.out.println("Enter 0 back to minu!");
		int backToMinu = input.nextInt();
		if(backToMinu == 0) {
			Control.minu();
		}
	} // search method
		
	public void sell() {
		for(int choices = 0; choices < amountOfBooks ; choices++) {
			System.out.println((choices+1) +") "+ allBooks[choices]);
		}
		System.out.print("Select a book! ");
		int selectBook = input.nextInt();
		System.out.println("It costs "+ priceOfBook[selectBook-1]+ "$");
		
		System.out.println("Do you want to buy it?"+ "\n1) Yes"+ "\n2) No");
		int buy = input.nextInt();
		
		if(buy == 1) {
			allBooks[selectBook-1] = "SOLD";
			System.out.println("congratulation! you bought a new book");
		}
		
		System.out.println("Enter 0 back to minu!");
		int backToMinu = input.nextInt();
		if(backToMinu == 0) {
			Control.minu();
		}
	}// sell method
		
	

}// Books class

