package shelter;

import pet.Pet;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Shelter {

    //Instance variables
    ArrayList<Pet> pets = new ArrayList<>();

    //Methods
    public void addPet(Pet pet){
        pets.add(pet);
    }

    public void adoptPet(Pet pet){
        pet.markAsAdopted();
    }

    public void feedAllPets(){
        for(Pet p : pets){
            p.feedThePet();
        }
    }

    public void feedAPet(Pet pet){
        pet.feedThePet();
    }

    public void viewAllPets(){
        for(Pet p : pets){
            System.out.println(p);
        }
    }

    public void saveAllPetsToAFile(){
        try(PrintWriter writer = new PrintWriter(new FileWriter("pets.txt"), true)){
            for(Pet p : pets){
                writer.println(p.toString());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void loadAllPetsFromAFile(){
        pets.clear();

        try (Scanner scanner = new Scanner(new File("pets.txt"))){
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                String[] split = line.split(",");

                String name = split[0];
                String species = split[1];
                int hungerLevel = Integer.parseInt(split[2]);
                int health = Integer.parseInt(split[3]);
                boolean adopted = Boolean.parseBoolean(split[4]);

                Pet pet = new Pet(name, species, hungerLevel, health, adopted);

                pets.add(pet);

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void degrade(){

        if (!pets.isEmpty()){for (Pet p : pets){
            if (p.getHungerLevel() < 100){
                p.setHungerLevel(p.getHungerLevel() + 5);
            }
            if (p.getHungerLevel() >= 100){
                p.setHealth(p.getHealth() - 5);
            }
            }
        }

    }

    //Getters
    public synchronized ArrayList<Pet> getPets() {
        return pets;
    }
}
