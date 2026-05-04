import java.util.Random;
public class Region{
	private String name;
	private String climate;
	private int difficulty;
	private Trainer[] trainerInRegion;
	private Pokemon[] wildPokemonRegion; 
	private String[][] regionMap;

	public Region(String name, int difficulty, String climate){
		this.name = name;
		this.difficulty = difficulty;
		this.climate = climate; 
		trainerInRegion = new Trainer[10];
		wildPokemonRegion = new Pokemon[20];
		regionMap = new String[5][5];
		for(int i = 0; i < 5; i++){
    		for(int j = 0; j < 5; j++){
        		regionMap[i][j] = "EMPTY";
    		}
		}
		
	}

	public Region(String name, String climate, int difficulty, Trainer[] trainerInRegion){
		this.name = name;
		this.climate = climate; 
		this.difficulty = difficulty;
		this.trainerInRegion = trainerInRegion;
		wildPokemonRegion = new Pokemon[20];
		regionMap = new String[5][5];
		for(int i = 0; i < 5; i++){
    		for(int j = 0; j < 5; j++){
        		regionMap[i][j] = "EMPTY";
    		}
		}
		
	}



	public String getName(){
		return name;
	}

	public String getClimate(){
		return climate;
	}

	public int getDifficulty(){
		return difficulty;
	}

	public Trainer[] getTrainerInRegion(){
		return trainerInRegion;
	}

	public Pokemon[] getWildPokemonRegion(){
		return wildPokemonRegion;
	}

	public String[][] getRegionMap(){
		return regionMap;
	}


	public void setName(String newName){
    	this.name = newName;
	}

	public void setClimate(String newClimate){
    	this.climate = newClimate;
	}

	public void setDifficulty(int newDifficulty){
    	this.difficulty = newDifficulty;
	}

	public void setTrainerInRegion(Trainer[] newTrainerInRegion){
    	this.trainerInRegion = newTrainerInRegion;
	}

	public void setWildPokemonRegion(Pokemon[] newWildPokemonRegion){
		this.wildPokemonRegion = newWildPokemonRegion;
	}

	public void setRegionMap(String[][] newRegionMap){
		this.regionMap = newRegionMap;
	}

	
	public void addTrainer(Trainer t){
		for (int i = 0; i < trainerInRegion.length; i++){
			if (trainerInRegion[i] == null){
				trainerInRegion[i] = t;
				return;
			}
			
		}
		System.out.println("Region is full.");
		
	}

	public void removeTrainer(String name){
		for (int i = 0; i < trainerInRegion.length; i++){
			if (trainerInRegion[i] != null && trainerInRegion[i].getName().equals(name)){
				trainerInRegion[i] = null;
				for (int r = 0; r < 5; r++){
					for(int c = 0; c < 5; c++){
						if (regionMap[r][c].equals("TRAINER:" + name.trim())){
							regionMap[r][c] = "EMPTY";
						}

					}
				}
				return;
			
			}
			
		}	
		System.out.println("Trainer is not found");
	}

	public void moveTrainer(String name, int newRow, int newCol){
		for (int i = 0; i < trainerInRegion.length; i++){
			if (trainerInRegion[i] != null && trainerInRegion[i].getName().equals(name)){
				if(newRow < 0 || newRow > 4 || newCol < 0 || newCol > 4){
    				System.out.println("Invalid coordinates.");
    					return;	
					}
				if(!regionMap[newRow][newCol].equals("EMPTY")){
    				System.out.println("That cell is occupied.");
    					return;
				}
				for (int r = 0; r < 5; r++){
					for(int c = 0; c < 5; c++){
						if (regionMap[r][c].equals("TRAINER:" + name)){
							regionMap[r][c] = "EMPTY";
						}
					}
				}
				regionMap[newRow][newCol] = "TRAINER:" + name;
				System.out.println(name + " has moved to position (" + newRow + ", " + newCol + ")!");
			}
		}
	}
	
	
	
	
	
	public void addWildPokemon(Pokemon p){
		Random rand = new Random();
    	for (int i = 0; i < wildPokemonRegion.length; i++){
        	if (wildPokemonRegion[i] == null){
            	wildPokemonRegion[i] = p;
            	int row = rand.nextInt(5);
            	int col = rand.nextInt(5);
            	while(!regionMap[row][col].equals("EMPTY")){
               		row = rand.nextInt(5);
                	col = rand.nextInt(5);
            }
            regionMap[row][col] = "POKEMON:" + p.getName();
            return;
        }
    }
    	System.out.println("Region is full.");
		
	}

	public void removeWildPokemon(String name){
		for (int i = 0; i < wildPokemonRegion.length; i++){
			if (wildPokemonRegion[i] != null && wildPokemonRegion[i].getName().equals(name)){
				wildPokemonRegion[i] = null;
				for (int r = 0; r < 5; r++){
					for(int c = 0; c < 5; c++){
						if (regionMap[r][c].equals("POKEMON:" + name)){
							regionMap[r][c] = "EMPTY";
						}

					}
				}
				return;
			}
		
		}
		System.out.println("Pokemon not found");
	}

	public Pokemon generateWildPokemon(){
		Random rand = new Random();
		int randomIndex = rand.nextInt(wildPokemonRegion.length);
		return wildPokemonRegion[randomIndex];
	}

	public void printMap(){
		for (int i = 0; i < regionMap.length; i++){
			for(int j = 0; j < regionMap[i].length; j++){
				System.out.print("[" + regionMap[i][j] + "]");
			}
			System.out.println();
		}
		
	}

	public void getDetails(){
		System.out.println("Name: " + name);
		System.out.println("Climate: " + climate);
		System.out.println("Difficulty: " + difficulty);
		for( int i = 0; i < trainerInRegion.length; i++){
			if (trainerInRegion[i] != null){
				System.out.println(trainerInRegion[i].getName());
			}
		}
		for( int i = 0; i < wildPokemonRegion.length; i++){
			if (wildPokemonRegion[i] != null){
				System.out.println(wildPokemonRegion[i].getName());
			}
		}
		printMap();
	}

	/*Write a Java method called describeRegion() for a Region class.
	Preconditions: The Region object has been initialized with a name (String), climate (String), difficulty (int), an array of Trainer objects called trainerInRegion (max 10), and an array of Pokemon objects called wildPokemonRegion (max 20). 
	Trainers have a getName() method. Pokemon have getName(), getType(), getLevel(), and getHealth() methods. Array slots may be null.
	Postconditions: The method prints the region's name, climate, and difficulty. It then lists all non-null trainers by name. It then lists all non-null wild Pokemon with their name, type, level, and health. 
	If there are no trainers, print 'No trainers in region.' If there are no wild Pokemon, print 'No wild Pokemon in region.'
	Level: Beginner Java, using for loops, if statements, and System.out.println."*/



    public void describeRegion() {
        // 1. Print basic region information
        System.out.println("Region: " + name);
        System.out.println("Climate: " + climate);
        System.out.println("Difficulty Level: " + difficulty);
        System.out.println("-----------------------------------");

        // 2. Check for and print Trainers
        boolean hasTrainers = false;
        
        // First, check if there is at least one non-null trainer
        for (int i = 0; i < trainerInRegion.length; i++) {
            if (trainerInRegion[i] != null) {
                hasTrainers = true;
                break; // Stop checking once we find at least one
            }
        }

        if (hasTrainers) {
            System.out.println("Trainers in region:");
            for (int i = 0; i < trainerInRegion.length; i++) {
                if (trainerInRegion[i] != null) {
                    System.out.println("- " + trainerInRegion[i].getName());
                }
            }
        } else {
            System.out.println("No trainers in region.");
        }
        
        System.out.println("-----------------------------------");

        // 3. Check for and print Wild Pokemon
        boolean hasPokemon = false;
        
        // First, check if there is at least one non-null Pokemon
        for (int i = 0; i < wildPokemonRegion.length; i++) {
            if (wildPokemonRegion[i] != null) {
                hasPokemon = true;
                break; // Stop checking once we find at least one
            }
        }

        if (hasPokemon) {
            System.out.println("Wild Pokemon in region:");
            for (int i = 0; i < wildPokemonRegion.length; i++) {
                if (wildPokemonRegion[i] != null) {
                    // Storing in a temporary variable 'p' makes the print statement cleaner
                    Pokemon p = wildPokemonRegion[i];
                    System.out.println("- " + p.getName() + 
                                       " | Type: " + p.getType() + 
                                       " | Level: " + p.getLevel() + 
                                       " | Health: " + p.getHealth());
                }
            }
        } else {
            System.out.println("No wild Pokemon in region.");
        	}
    	}
}




