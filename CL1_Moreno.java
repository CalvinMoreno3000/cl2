/* Calvin Moreno
[CS1101] Comprehensive Lab 1
This work is to be done individually. It is not permitted to.
share, reproduce, or alter any part of this assignment for any
purpose. Students are not permitted to share code, upload
this assignment online in any form, or view/receive/
modifying code written by anyone else. This assignment is
part. of an academic course at The University of Texas at El
Paso and a grade will be assigned for the work produced
individually by
the student. */
import java.io.File;
import java.util.Scanner;

public class CL1_Moreno {
		static Scanner userInput = new Scanner(System.in);
		static String[] vacationNames = new String[30];
		static String[] vacationTypes = new String[30];
		static double[] vacationPrices = new double[30];
		static double subtotal = 0;
		static int totalTickets = 0;
		static int totalVacations = 0;
		static boolean running = true;

		public static void main(String[] args){
			
			
			loadVacations("vacation_planner.txt");
			
			
			while(running){
				
				displayMenu();
				int choice = userInput.nextInt();
				switch (choice) {

					case 1: 
						order();
					break;

					case 2:
						viewCart();
					break;

					case 3:
						manageOrder();
					break;

					case 4:
						checkout();
					break;

					case 5:
						System.out.println("Thank you for using Miner Vacation Planner!");
							running = false;
					break;

					case 6:
						vacationPriceSummary();
					break;	
					
					default:
						System.out.println("Invalid Choice");
					break;
				
				}
			}
			
	}

		public static void displayMenu(){
			System.out.println("==== Miner Vacation Planner ====");
			System.out.println("1. Order");
			System.out.println("2. View Cart");
			System.out.println("3. Manage Order");
			System.out.println("4. Checkout");
			System.out.println("5. Exit");
			System.out.println("6. Vacation Price Summary");
			System.out.print("Select an option:");
		}

		public static void loadVacations(String filename){
			
			try {
				File file = new File(filename);
				Scanner scan = new Scanner(file);

				while(scan.hasNextLine()){
					vacationNames[totalVacations] = scan.next();   
					vacationTypes[totalVacations] = scan.next();   
					vacationPrices[totalVacations] = scan.nextDouble(); 
					totalVacations++;
				}

				


			} catch(Exception e){
				System.out.println(e);
			}
		}

		public static void order(){
			System.out.println("Select Vacation Type:");
			System.out.println("1) Resort");
			System.out.println("2) Experience");
			System.out.println("3) Activity");
			System.out.println("4) Travel");
			System.out.println("5) Event");
			System.out.println("6) Cruise");
			
			
			int choice = userInput.nextInt();

			switch (choice) {
					case 1: 
						displayVacationType("Resort");
					break;

					case 2:
						displayVacationType("Experience");
					break;

					case 3:
						displayVacationType("Activity");
					break;

					case 4:
						displayVacationType("Travel");
					break;

					case 5:
						displayVacationType("Event");
					break;

					case 6:
						displayVacationType("Cruise");
					break;	
					
					default:
						System.out.println("Invalid Choice");
					break;
				

			}
			System.out.print("Select vacation number: ");
			int vacationChoice = userInput.nextInt();
			System.out.print("How many tickets? ");
			int qty = userInput.nextInt();
			totalTickets += qty;
			subtotal += vacationPrices[vacationChoice - 1] * qty;
			System.out.println("Added to cart!");


			
		}

		public static void displayVacationType(String ticketType){
			System.out.println("\nAvailable Spots:");

			for(int i = 0; i < totalVacations; i++){
				if(vacationTypes[i].equals(ticketType)){
					System.out.println((i + 1) +") " + vacationNames[i] + " - $" + vacationPrices[i]);
				}
			}
		}

		public static void viewCart(){
			if( totalTickets == 0){
				System.out.println("No items have been picked");
			}
			else{ 
				System.out.println("Total Tickets:" + totalTickets);
				System.out.println("Subtotal: $" + subtotal);
			}
		}
		
		public static void manageOrder(){
			System.out.println("Are you sure you would like to clear the cart? (yes/no):");
			String answer = userInput.next();
			
			if(answer.equals("yes")){
				totalTickets = 0;
				subtotal = 0;
				System.out.println("Cart cleared.");
			}
			else {
				System.out.println("Cart not changed, returning to the main menu");
			}
			
		}

		public static void checkout(){
			System.out.println("Total Tickets: " + totalTickets);
			System.out.println("Subtotal:" + subtotal);
			double tax = subtotal * 0.0825;
			System.out.println("Tax:" + tax);

			System.out.println("Gold_pass or Regular? (Gold_pass or Regular):");
			String answer =userInput.next();

			if(answer.equals("Gold_pass")){
				System.out.println("Gold Pass includes a $7.00 fee");
				subtotal = subtotal + 7.00;
			}

			boolean validCard = false;
			while(validCard == false){
				System.out.print("Enter 16-digit credit card number:");
				String cardNumber = userInput.next();

				if(cardNumber.length() == 16){
					validCard = true;
				}
				else {
					System.out.println("Invalid car number. Please enter 16 digits");
				}
			}

			double finalTotal = subtotal + tax;
			System.out.println("Would you like to make a donation to UTEP students? (Yes/No)");
			String donation = userInput.next();

			if(donation.equals("Yes")){
				System.out.println("What percentage of donation would they like to add?");
				double donationPercent = userInput.nextDouble();
				double donationAmount = finalTotal * (donationPercent / 100);
				finalTotal += donationAmount;
			}
			

			
			printVacationPlan(finalTotal);
			running = false; 
		}

		public static void printVacationPlan(double finalTotal){
			System.out.println("===== RECEIPT =====");
			System.out.println("Total Tickets: " + totalTickets);
			System.out.println("Final Total: $" + finalTotal);
			System.out.println("Thank you for your purchase!");
		}

		// Can you write a Java method called vacationPriceSummary() for my Miner Vacation Planner. 
		// Pre Conditions: the arrays  vacationNames, vacationTypes, and vacationPrices are already filled from the file, 
		// totalVacations shows how many vacations there are, all arrays match up so each index is the same vacation, 
		// and all prices are valid numbers. 
		// Post Conditions: the method will go through all the vacations and figure out the lowest price and which vacation it belongs to, 
		// the highest price and which vacation it belongs to, and the average price of all vacations, then print everything out in a clean 
		// way without changing any of the original data. 
		// Level: Beginner and uses variable declaration, conditional statements or switches, loops, file reading, scanners, methods, 
		// and 1D arrays.

		public static void vacationPriceSummary(){
			System.out.println("\n===== Vacation Price Summary =====");
    
    		double lowest = vacationPrices[0];
    		double highest = vacationPrices[0];
    		double total = 0;
    
   		 // loop to find lowest, highest and sum
    		for(int i = 0; i < totalVacations; i++){
        	if(vacationPrices[i] < lowest) lowest = vacationPrices[i];
        	if(vacationPrices[i] > highest) highest = vacationPrices[i];
        	total += vacationPrices[i];
    	}
    
   		 // print lowest
   		 	System.out.println("Lowest Price ($" + lowest + "):");
    		for(int i = 0; i < totalVacations; i++){
        	if(vacationPrices[i] == lowest){
            System.out.println("  - " + vacationNames[i] + " (" + vacationTypes[i] + ")");
       	 	}
    	}
    
    	// print highest
    		System.out.println("Highest Price ($" + highest + "):");
    		for(int i = 0; i < totalVacations; i++){
        	if(vacationPrices[i] == highest){
            System.out.println("  - " + vacationNames[i] + " (" + vacationTypes[i] + ")");
       		}
    	}
    
    	// print average
    		double average = Math.round((total / totalVacations) * 100.0) / 100.0;
    		System.out.println("Average Price: $" + average);

		}
		
		
		
}