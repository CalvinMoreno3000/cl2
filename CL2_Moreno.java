/* Calvin Moreno
[CS1101] Comprehensive Lab 2
This work is to be done individually. It is not
permitted
to. share, reproduce, or alter any part of this
assignment
for any purpose. Students are not permitted
to share code,
upload this assignment online in any form, or
view/receive/ modifying code written by
anyone else. This
assignment is part of an academic course at
The University
of Texas at El Paso and a grade will be
assigned for the
work produced individually by the student.
*/
import java.io.File;
import java.util.Random;
import java.util.Scanner;


public class CL2_Moreno{
	static Scanner userInput = new Scanner(System.in);
	static boolean running = true;


	public static void main(String[] args){
		Region region = new Region("Kanto", 1, "Warm");

		Pokemon[] pokedex = loadPokedex("pokedex.txt");
		loadEvolve("Evolve.txt", pokedex);

		while(running){
			
			displayMenu();
			int choice = userInput.nextInt();
			userInput.nextLine();
			switch (choice){
				case 1: 
					region.describeRegion();	
				break;

				case 2:
					manageTrainer(region);
				break;

				case 3:
					manageWildPokemon(region, pokedex);
				break;

				case 4:
    				modifyTrainer(region);	
				break;

				case 5:
					modifyPokemon(region);
				break;

				case 6:
					pokemonList(region);
				break;	
				
				case 7:
					Evolve(region);
				break;

				case 8:
					viewMove(region);
				break;

				case 9:
					running = false;
				break;
					
				default:
					System.out.println("Invalid Choice");
				break;
			}

		}





	}

	public static void displayMenu(){
		System.out.println("******************************");
		System.out.println("* Welcome to Poke-Miner *");
		System.out.println("******************************");
		System.out.println("1. Show Everything in Region");
		System.out.println("2. Add/Remove Trainer to Region");
		System.out.println("3. Add/Remove Wild Pokémon to Region");
		System.out.println("4. Modify Trainer");
		System.out.println("5. Add/remove Pokémon from Trainer");
		System.out.println("6. List Pokémon in Trainer");
		System.out.println("7. Evolve Trainers' Pokémon");
		System.out.println("8. View/Move on Region Map");
		System.out.println("9. Exit");
		System.out.println("**************************");
		System.out.print("Select an option:");
	}

	public static Pokemon[] loadPokedex(String filename){

		try{
			File file = new File(filename);
			Scanner scan = new Scanner(file);

			Pokemon[] pokedex = new Pokemon[20];
			int count = 0;

			while(scan.hasNext()){
				String name = scan.next();   
				String type = scan.next();   
				int health = scan.nextInt();
				double attackDamage = scan.nextDouble(); 
				pokedex[count] = new Pokemon(name, type, 1, health, attackDamage); 
				count++;

				}
			return pokedex;
			}	
				catch(Exception e){
				System.out.println(e);
			}
			return null;


		}
	
	public static void loadEvolve(String filename, Pokemon[] pokedex){
		
		try{
			File file = new File(filename);
			Scanner scan = new Scanner(file);

			while(scan.hasNext()){
				String name = scan.next();
				String hasEvlovedTo = scan.next();
				for (int i = 0; i < pokedex.length; i++){
					if(pokedex[i] != null && pokedex[i].getName().equals(name)){
						pokedex[i].setEvolvesTo(hasEvlovedTo);
					}
				}

			
			}

		}
		catch(Exception e){
			System.out.println(e);
		}
	
	}

	public static void manageTrainer(Region region){
		System.out.println("Would you like to add or remove a trainer to/from the region?");
		String answer = userInput.nextLine();

		if(answer.equals("add")){
			System.out.println("Enter starting position(row, col):");
			int row = userInput.nextInt();
			int col = userInput.nextInt();
			userInput.nextLine();
			System.out.println("Trainer Name: ");
			String trainerName = userInput.nextLine();
			Trainer t = new Trainer(trainerName);
			region.getRegionMap()[row][col] = "TRAINER:" + trainerName.trim();
			region.addTrainer(t);
			System.out.println(trainerName + " has been added at position (" + row + ", " + col + ")!");
			System.out.println("Trainer successfully added!");
			}
		else if(answer.equals("remove")){
			System.out.println("Which Trainer do you want to remove?");
        	String trainerName = userInput.nextLine();
        	region.removeTrainer(trainerName);
        	System.out.println("Trainer successfully removed!");
			}
		else {
			System.out.println("Invalid answer. choose add or remove");
		}
	}

	public static void manageWildPokemon(Region region, Pokemon[] pokedex){
		System.out.println("Would you like to add or remove wild Pokemon to/from the region?");
    	String answer = userInput.next();

    	if(answer.equals("add")){
			Random rand = new Random();
			int randomIndex = rand.nextInt(20);
			Pokemon wild = pokedex[randomIndex];
			Pokemon newWild = new Pokemon(wild.getName(), wild.getType(), wild.getLevel(), wild.getHealth(), wild.getAttackDamage());
			newWild.setEvolvesTo(wild.getEvolvesTo());
			region.addWildPokemon(newWild);
			System.out.println("There's a new wild Pokemon called " + newWild.getName() + " in the region!");
		}
		else if(answer.equals("remove")){
			System.out.println("Wild Pokemon: ");
			String pokemonName = userInput.next();
			region.removeWildPokemon(pokemonName);
			System.out.println(pokemonName + " has fled the region.");
		}
		else{
			System.out.println("Invalid answer. Choose add or remove.");
		}

	}

	public static void modifyTrainer(Region region){
		System.out.println("Which trainer would you like to change?");
		String answer = userInput.nextLine();
		boolean found = false;

		for (int i = 0; i < region.getTrainerInRegion().length; i++){
			if(region.getTrainerInRegion()[i] != null && region.getTrainerInRegion()[i].getName().equals(answer)){

				found = true;
				Trainer t = region.getTrainerInRegion()[i];

				t.getDetails();

				System.out.println("Would you like to modify name, champ status, partner, or continue?");
				String modify = userInput.nextLine();

				if(modify.equals("name")){
					System.out.println("New Trainer Name: ");
					String newName = userInput.nextLine();

					t.setName(newName);
					t.getDetails();
				}
				else if(modify.equals("champ status")){
					System.out.println("Is Champion? (true/false)");
					boolean champ = userInput.nextBoolean();
					userInput.nextLine();

					t.setPokemonChampion(champ);
					t.getDetails();
				}
				else if(modify.equals("partner")){
					System.out.println("Enter partner Pokemon name: ");
					String partnerName = userInput.nextLine();

					t.choosePartner(partnerName);
					t.getDetails();
				}
				else if(modify.equals("continue")){
					return;
				}
				else{
					System.out.println("Invalid option.");
				}

				return;
			}
		}

			if(!found){
			System.out.println("Trainer not found.");
		}

	}

	public static void modifyPokemon(Region region){
    System.out.println("Which trainer would you like to add/remove Pokemon for?");
    String answer = userInput.nextLine();
    boolean trainerFound = false;

    for (int i = 0; i < region.getTrainerInRegion().length; i++){
        if(region.getTrainerInRegion()[i] != null && region.getTrainerInRegion()[i].getName().equals(answer)){
            trainerFound = true;
            System.out.println("Would you like to add or remove Pokemon for Trainer?");
            String addRemove = userInput.nextLine();

            if(addRemove.equals("add")){
                boolean hasWild = false;

                for(int j = 0; j < region.getWildPokemonRegion().length; j++){
                    if(region.getWildPokemonRegion()[j] != null){
                        hasWild = true;
                        break;
                    }
                }

                if(!hasWild){
                    System.out.println("No wild Pokemon in the region.");
                    return;
                }

                Pokemon encountered = null;
                while(encountered == null){
                    encountered = region.generateWildPokemon();
                }

                System.out.println("Pokemon Encountered:");
                encountered.getDetails();
                double catchRate = 100 / (encountered.getLevel() * 0.5);
                Random rand = new Random();
                int r = rand.nextInt(101);

                if(r > catchRate){
                    System.out.println("The Pokemon fled! Catch failed.");
                }
                else {
                    region.getTrainerInRegion()[i].addPokemon(encountered);
                    region.removeWildPokemon(encountered.getName());

                    System.out.println("There's a new team addition for " + answer + "!");
                }

                return;
            }
            else if(addRemove.equals("remove")){
                System.out.println("Which Pokemon do you want to remove?");
                String pokemonName = userInput.nextLine();

                region.getTrainerInRegion()[i].removePokemon(pokemonName);

                return;
            }
            else {
                System.out.println("Invalid option.");
                return;
            }
        }
    }

    	if(!trainerFound){
        	System.out.println("Trainer not found.");
    	}
	}

	public static void pokemonList(Region region){
		System.out.println("Which trainers Pokemon do you want to see?");
		String answer = userInput.nextLine();
		boolean trainerFound = false;
		
		for (int i = 0; i < region.getTrainerInRegion().length; i++){
			if(region.getTrainerInRegion()[i] != null && region.getTrainerInRegion()[i].getName().equals(answer)){
				System.out.println(answer + "'s Pokemon Team:");
				trainerFound = true;
				for(int j = 0; j < region.getTrainerInRegion()[i].getPokemonTeam().length; j++){
					if(region.getTrainerInRegion()[i].getPokemonTeam()[j] != null){
						Pokemon p = region.getTrainerInRegion()[i].getPokemonTeam()[j];
						System.out.println(p.getName() + ", Type: " + p.getType() + ", Level: " + p.getLevel() + ", Health: " + p.getHealth());
					}

				}
			} 
		}if(!trainerFound){
        	System.out.println("Trainer not found.");
		}

	}

	public static void Evolve(Region region){
		System.out.println("Which trainers Pokemon do you want to evolve?");
		String answer = userInput.nextLine();
		boolean trainerFound = false;

		for (int i = 0; i < region.getTrainerInRegion().length; i++){
			if(region.getTrainerInRegion()[i] != null && region.getTrainerInRegion()[i].getName().equals(answer)){
			System.out.println(answer + "'s Pokemon Team:");
			trainerFound = true;
				for(int j = 0; j < region.getTrainerInRegion()[i].getPokemonTeam().length; j++){
					if(region.getTrainerInRegion()[i].getPokemonTeam()[j] != null){
						Pokemon p = region.getTrainerInRegion()[i].getPokemonTeam()[j];
						System.out.println(p.getName() + ", Type: " + p.getType() + ", Level: " + p.getLevel() + ", Health: " + p.getHealth());
					}
				}
				System.out.println("Which Pokemon do you want to evolve?");
				String answer2 = userInput.nextLine();
				for(int r = 0; r < region.getTrainerInRegion()[i].getPokemonTeam().length; r++){
					if(region.getTrainerInRegion()[i].getPokemonTeam()[r] != null && region.getTrainerInRegion()[i].getPokemonTeam()[r].getName().equals(answer2)){
						region.getTrainerInRegion()[i].getPokemonTeam()[r].evolve();
						region.getTrainerInRegion()[i].getPokemonTeam()[r].getDetails();
					}
				}
			}
		} if (!trainerFound){
        	System.out.println("Trainer not found.");
		}
	}

	public static void viewMove(Region region){
		System.out.println("Would you like to view the map or move a trainer?");
		String answer = userInput.nextLine();
		if (answer.equals("view")){
			region.printMap();
		} 
		else if(answer.equals("move")){
			System.out.println("Which Trainer do you want to move?");
			String answer2 = userInput.nextLine();
			boolean trainerFound = false;
			for (int i = 0; i < region.getTrainerInRegion().length; i++){
				if(region.getTrainerInRegion()[i] != null && region.getTrainerInRegion()[i].getName().equals(answer2)){
				trainerFound = true;
				System.out.println("Enter starting position(row, col):");
				int row = userInput.nextInt();
				int col = userInput.nextInt();
				userInput.nextLine();
				region.moveTrainer(answer2, row, col);
				}
			}if (!trainerFound){
        	System.out.println("Trainer not found.");
			} 
		} else {
        System.out.println("Invalid option.");
    	}
		
	}

}




