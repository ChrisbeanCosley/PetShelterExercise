package main;

import pet.DecreasePetStats;
import pet.Pet;
import shelter.Shelter;

import java.io.File;
import java.util.Scanner;

public class MainMethod {


    public void run(){
        Scanner input = new Scanner(System.in);
        Shelter shelter = new Shelter();
        DecreasePetStats decreasePetStats = new DecreasePetStats(shelter);
        decreasePetStats.start();

        File file = new File("pets.txt");

        if (file.exists() && file.length() > 0) {
            shelter.loadAllPetsFromAFile();
        }

        boolean isRunning = true;

        while(isRunning){

            System.out.println("Welcome to the Shelter! please select an option: ");
            System.out.println("1 - Add a pet to the shelter");
            System.out.println("2 - Adopt a pet ");
            System.out.println("3 - Feed all pets");
            System.out.println("4 - Feed a pet");
            System.out.println("5 - View the status of all pets");
            System.out.println("6 - Save the list of pets to a file");
            System.out.println("7 - Load pets from a file");
            System.out.println("8 - Exit");
            System.out.println("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Enter the name of the pet you want to add: ");
                    String name = input.nextLine();
                    System.out.println("Enter the species of the pet you want to add: ");
                    String species = input.nextLine();
                    System.out.println("Enter the hunger level of the pet you want to add: ");
                    int hungerLevel = input.nextInt();
                    input.nextLine();
                    System.out.println("Enter the health of the pet you want to add: ");
                    int health = input.nextInt();
                    input.nextLine();
                    System.out.println("Enter the adoption status of the pet you want to add: ");
                    boolean adopted = input.nextBoolean();
                    Pet newPet = new Pet(name, species, hungerLevel, health, adopted);
                    shelter.addPet(newPet);
                    break;

                case 2:
                    boolean petAdopted = false;
                    while (!petAdopted) {
                        System.out.println("Enter the name of the pet you want to adopt: ");
                        String adoptedName = input.nextLine();
                        Pet petToAdopt = null;
                        for (Pet p : shelter.getPets()){
                            if (p.getName().equalsIgnoreCase(adoptedName)){
                                petToAdopt = p;
                            }
                        }
                        if (petToAdopt != null){
                            if (!petToAdopt.isAdopted()){
                                System.out.println(petToAdopt.getName() + " has been adopted!");
                                shelter.adoptPet(petToAdopt);
                                petAdopted = true;
                            }else if (petToAdopt.isAdopted() == true) {
                                System.out.println("The pet you want to adopt is already adopted");
                                petAdopted = true;
                            }

                        } else {
                            System.out.println("The pet you want to adopt does not exist, please re-enter their name");
                            petAdopted = false;
                        }

                    }
                    break;

                case 3:
                    shelter.feedAllPets();
                    System.out.println("All pets have been fed!");
                    break;

                case 4:
                    boolean petFed = false;
                    while (!petFed) {
                        System.out.println("Enter the name of the pet you want to feed: ");
                        String fedName = input.nextLine();
                        Pet petToFeed = null;
                        for (Pet p : shelter.getPets()){
                            if (p.getName().equalsIgnoreCase(fedName)){
                                petToFeed = p;
                            }
                        }
                        if (petToFeed != null){
                            System.out.println(petToFeed.getName() + " has been fed!");
                            shelter.feedAPet(petToFeed);
                            petFed = true;

                        } else {
                            System.out.println("The pet you want to feed does not exist, please re-enter their name");
                            petFed = false;
                        }

                    }
                    break;

                case 5:
                    shelter.viewAllPets();
                    break;

                case 6:
                    shelter.saveAllPetsToAFile();
                    System.out.println("All pets saved!");
                    break;

                case 7:
                    shelter.loadAllPetsFromAFile();
                    System.out.println("All pets loaded!");
                    break;

                case 8:
                    shelter.saveAllPetsToAFile();
                    isRunning = false;
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again");
                    break;

            }


        }


    }

    public static void main(String[] args) {
        MainMethod main = new MainMethod();
        main.run();
    }
}
