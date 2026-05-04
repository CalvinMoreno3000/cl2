public class Pokemon{
	private String name;
	private String type;
	private int level;
	private int health;
	private double attackDamage;
	private String evolvesTo;
	private boolean hasEvolved;

	public Pokemon(String name, String type){
		this.name = name;
		this.type = type;
	}

	public Pokemon(String name, String type, int level, int health, double attackDamage){
		this.name = name;
		this.type = type;
		this.level = level; 
		this.health = health;
		this.attackDamage = attackDamage;

	}

	public String getName(){
		return name;
	}

	public String getType(){
		return type;
	}

	public int getLevel(){
		return level;
	}

	public int getHealth(){
		return health;
	}

	public double getAttackDamage(){
		return attackDamage;
	}

	public String getEvolvesTo(){
		return evolvesTo;
	}


	public boolean getHasEvolved(){
		return hasEvolved;
	}

	public void setName(String newName){
		this.name = newName;
	}


	public void setType(String newType){
		this.type = newType;
	}

	public void setLevel(int newLevel){
		this.level = newLevel;
	}

	public void setHealth(int newHealth){
		this.health = newHealth;
	}

	public void setAttackDamage(double newAttackDamage){
		this.attackDamage = newAttackDamage;

	}

	public void setEvolvesTo(String newEvolvesTo){
		this.evolvesTo = newEvolvesTo;
	}

	public void setHasEvolved(boolean newHasEvolved){
		this.hasEvolved = newHasEvolved;
	}

	public void levelUp(){
		level = level + 1;
		health = health + 14;
		attackDamage = attackDamage + 1;

	}

	public void speak(){
		System.out.println(name + " " + name);
	}

	public void getDetails(){
		System.out.println("Name: " + name);
		System.out.println("Type: " + type);
		System.out.println("Level: " + level);
		System.out.println("Health: " + health);
		System.out.println("AttackDamage: " + attackDamage);
	
	}

	public void evolve(){
		if (hasEvolved == true){
			System.out.println("The Pokemon has already evolved");
			return; 
		}
		if(evolvesTo == null){
        System.out.println("This Pokemon cannot evolve.");
        return;
    }
		
		setName(evolvesTo);
		level = level + 1;
		health = health + 20;
		attackDamage = attackDamage + 3;
		hasEvolved = true;
		System.out.println("Your Pokemon has evolved into" + getName());
		

	}











}





