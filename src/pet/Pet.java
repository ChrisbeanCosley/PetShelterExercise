package pet;

public class Pet {

    //Instance variables
    private String name;
    private String species;
    private int hungerLevel;
    private int health;
    private boolean adopted;

    //Constructors
    public Pet(String name, String species, int hungerLevel, int health, boolean adopted) {
        this.name = name;
        this.species = species;
        this.hungerLevel = hungerLevel;
        this.health = health;
        this.adopted = adopted;
    }

    //Methods
    public void feedThePet(){
        setHungerLevel(0);
    }

    public void checkHealth(){
        getHealth();
    }

    public void markAsAdopted(){
        setAdopted(true);
    }




    //Getters
    public boolean isAdopted() {
        return adopted;
    }

    public int getHealth() {
        return health;
    }

    public int getHungerLevel() {
        return hungerLevel;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    //Setters
    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setHungerLevel(int hungerLevel) {
        this.hungerLevel = hungerLevel;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }


    //ToString Method

    @Override
    public String toString() {
        return name + "," + species + "," + hungerLevel + "," + health + "," + adopted;

    }
}
