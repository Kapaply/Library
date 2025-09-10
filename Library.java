package lib;

import java.util.Scanner;

public class Library {

	public static void main(String[] args) {

		Scanner keyboard = new Scanner(System.in);
		
		Book [] inventory;
		
        String title;
        String author;
        
        long ISBN;
        double price;
        
		int maxBooks;
		int choice;
		int lockdown = 0;
		int password = 249;
		int choice_3 = 0;
		
		System.out.println("Welcome to the Book Vault 2.0!");

		System.out.print("Please enter the maximum number of books your bookstore can contain: ");
		maxBooks = keyboard.nextInt();

	    inventory = new Book[maxBooks];

		do {

			if (lockdown == 8) {
				System.out.println("Program detected suspicious activities and will terminate immediately");

				break;

			}

			System.out.print("\nWhat do you want to do?\n" + "1. Enter new books (password required)\n"
					+ "2. Change information of a book (password required)\n"
					+ "3. Display all books by a specific author\n" + "4. Display all books under a certain a price.\n"
					+ "5. Quit\n" + "Please enter your choice >");
			choice = keyboard.nextInt();

			switch (choice) {

			case 1:
				System.out.print("\nPlease enter the password: ");
				int attempt = keyboard.nextInt();

				 
					for (int i = 0; i < 2; i++) {
						for (int j = 0; j<2; j++) {
						   if (attempt != password) {
						   System.out.print("Password incorrect, try again: ");
						   attempt = keyboard.nextInt();
						   lockdown++;
						break;}
						}
						if (attempt == password)
							break;}
						
						if (attempt != password)
							break;
						
		
					System.out.print("How many books would you like to add? ");
					int addBooks = keyboard.nextInt();
					int emptySpace = 0;


					for (int i = 0; i < maxBooks; i++) {
						if (inventory[i] == null)
							emptySpace++;
					}

					if (addBooks > maxBooks)
						System.out.println("You do not have enough space to hold these books, you only have "+ emptySpace +" free spaces.");

					else {

						if (emptySpace >= addBooks) {
							int stop = 0;

							for (int i = 0; i < maxBooks; i++) {
								if (inventory[i] == null) {
									
									System.out.println("\nPlease enter the information for Book " + (i + 1) + ":");

									System.out.print("Enter the book author:");
									keyboard.nextLine();
									author = keyboard.nextLine();
									
									System.out.print("Enter the book title:");
									
									title = keyboard.nextLine();
									
								
									System.out.print("Enter the book ISBN:");
									ISBN = keyboard.nextLong();
									keyboard.nextLine();  
									
									System.out.print("Enter the book price:");
									price = keyboard.nextDouble();
									

									inventory[i] = new Book(title, author, ISBN, price);

									stop++;
									if (stop == addBooks) {
									    System.out.println("Books have been successfully added.");
									    break;
									}

								}
							}
						}
						else if (emptySpace < addBooks)
							System.out.println("You do not have enough space to hold these books, you only have "+ emptySpace +" free spaces.");
					}

				break;
				
			case 2:
				
				System.out.print("Please enter the password: ");
			    attempt = keyboard.nextInt();

				 
					for (int i = 0; i < 2; i++) {
						for (int j = 0; j<2; j++) {
						   if (attempt != password) {
						   System.out.print("Password incorrect, try again: ");
						   attempt = keyboard.nextInt();
						   
						break;}
						}
						if (attempt == password)
							break;}
						
						if (attempt != password)
							break;
					
					System.out.print("\nWhat book number do you wish to update? ");
					int choice_2 = keyboard.nextInt();
					
					
						while(inventory[choice_2-1]==null) {
						System.out.print("No book was found in this location, would you like to \n"+"   1.Enter a new book" +"\n   2.Go to the main menu"+"\nChoice:");
					    choice_3 = keyboard.nextInt();
					    if (choice_3==2)
					    	break;
						
						
						System.out.print("\nWhat book number do you wish to update?");
						choice_2 = keyboard.nextInt();
						
						}
						
						if (inventory[choice_2-1]==null)
							break;

						System.out.println("Book #"+choice_2);
						System.out.println(inventory[choice_2-1]);
						
						while(true) {
						  System.out.print("\nWhat information would you like to change?\n" 
						        + "    1. author\n"
								+ "    2. title\n"
								+ "    3. ISBN\n" 
								+ "    4. price\n"
								+ "    5. Quit\n" + "Please enter your choice >");
						  int choice_4 = keyboard.nextInt();
						  
						  if (choice_4 == 5)
							  break;
						  
						  switch (choice_4) {
						  
					        case 1:
					            System.out.print("Please enter the updated author name: ");
					            keyboard.nextLine();
					            String newAuthor = keyboard.nextLine();
					            inventory[choice_2-1].setAuthor(newAuthor);
					            System.out.println("Author updated successfully.\n");
					            System.out.println(inventory[choice_2-1]);
					            break;

					        case 2:
					            System.out.print("Please enter the updated title: ");
					            keyboard.nextLine();
					            String newTitle = keyboard.nextLine();
					            inventory[choice_2-1].setTitle(newTitle);
					            System.out.println("Title updated successfully.\n");
					            System.out.println(inventory[choice_2-1]);
					            break;

					        case 3:
					            System.out.print("Please enter the updated ISBN: ");
					            keyboard.nextLine();
					            long newISBN = keyboard.nextLong();
					            inventory[choice_2-1].setISBN(newISBN);
					            System.out.println("ISBN updated successfully.\n");
					            System.out.println(inventory[choice_2-1]);
					            break;

					        case 4:
					            System.out.print("Please enter the updated price: ");
					            keyboard.nextLine();
					            double newPrice = keyboard.nextDouble();
					            inventory[choice_2-1].setPrice(newPrice);
					            System.out.println("Price updated successfully.\n");
					            System.out.println(inventory[choice_2-1]);
					            break;
		
						  }
						  
						}
						
			case 3:
				
				System.out.print("\nPlease enter the author's name: ");
				keyboard.nextLine();
				String search = keyboard.nextLine();
				
			    boolean found = false;  

			    for (int i = 0; i < maxBooks; i++) {
			        if (inventory[i] != null && inventory[i].getAuthor().equalsIgnoreCase(search)) {
			            System.out.println("\n" + inventory[i]);
			            found = true;  }
			    }
			    
			    if (!found) 
			        System.out.println("No books found by the author:" + search);
			    break;
			    
			    
			case 4:
				
				System.out.print("\nPlease enter the max price: ");
				int search_2 = keyboard.nextInt();
				
				boolean found_2 = false;
				
				for (int i = 0; i < maxBooks; i++) {
			        if (inventory[i] != null && inventory[i].getPrice()<search_2) {
			            System.out.println("\nBook #"+(i+1)+"\n" + inventory[i]);
			            found_2 = true;  }
			    }
				
			    if (!found_2) 
			        System.out.println("No books were found below that price");
			}

		} while (choice != 5);

		System.out.println("Goodbye!");

	}

}