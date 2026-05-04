public class Trainer{
	private String name;
	private Pokemon[] pokemonTeam;
	private String[] badges;
	private boolean pokemonChampion;
	private Pokemon partner;

	public Trainer(String name){
		this.name = name;
		pokemonTeam = new Pokemon[6];
		badges = new String[5];
		
	}

	public Trainer(String name, Pokemon[] pokemonTeam, String[] badges, boolean pokemonChampion){
		this.name = name;
		this.pokemonTeam = pokemonTeam ;
		this.badges = badges ; 
		this.pokemonChampion = pokemonChampion;

	}

	public String getName(){
		return name;
	}

	public Pokemon[] getPokemonTeam(){
		return pokemonTeam;
	}

	public String[] getBadges(){
		return badges;
	}

	public boolean getPokemonChampion(){
		return pokemonChampion;
	}

	public Pokemon getPartner(){
		return partner;
	}

	public void setName(String newName){
		this.name = newName;
	}


	public void setPokemonTeam(Pokemon[] newPokemonTeam){
		this.pokemonTeam = newPokemonTeam;
	}

	public void setBadges(String[] newBadges){
		this.badges = newBadges;
	}

	public void setPokemonChampion(boolean newPokemonChampion){
		this.pokemonChampion = newPokemonChampion;
	}

	public void setPartner(Pokemon newPartner){
		this.partner = newPartner;

	}

	public void addPokemon(Pokemon p){
		for (int i = 0; i < pokemonTeam.length; i++){
			if (pokemonTeam[i] == null){
				pokemonTeam[i] = p;
				return;
			}
				
		}
		System.out.println("Team is full.");
	}

	public void removePokemon(String name){
		for (int i = 0; i < pokemonTeam.length; i++){
			if (pokemonTeam[i] != null && pokemonTeam[i].getName().equals(name)){
				pokemonTeam[i] = null;
				return;
			
			}
			
		}	
		System.out.println("Pokemon is not found");
	}

	public void trainPokemon(){
		for (int i = 0; i < pokemonTeam.length; i++){
			if(pokemonTeam[i] != null){
				pokemonTeam[i].levelUp();

			}
			
		}
	}

	public void getDetails(){
		System.out.println("Name: " + name);
		for( int i = 0; i < pokemonTeam.length; i++){
			if (pokemonTeam[i] != null){
				System.out.println(pokemonTeam[i].getName());
			}
		}
		for(int i = 0; i < badges.length; i++){
    		if(badges[i] != null){
        		System.out.println("Badge: " + badges[i]);
    	}
	}
		System.out.println("PokemonChampion: " + pokemonChampion);
		if(partner != null){
    	System.out.println("Partner: " + partner.getName());
		}

	}

	public void choosePartner(String name){
		for( int i = 0; i < pokemonTeam.length; i++){
			if (pokemonTeam[i] != null && pokemonTeam[i].getName().equals(name)){
				this.partner = pokemonTeam[i];
				return;
			}
			
		}
		System.out.println("Pokemon not found");
	}






}