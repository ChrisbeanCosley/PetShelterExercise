package pet;

import shelter.Shelter;

public class DecreasePetStats extends Thread {

    private Shelter shelter;
    private boolean allPetsAreDead = false;

    public DecreasePetStats(Shelter shelter) {
        this.shelter = shelter;
    }
    @Override
    public void run() {

        while (!allPetsAreDead){

            try {
                sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if (!shelter.getPets().isEmpty()){

                System.out.println("Updating pet stats...");
                shelter.degrade();

                int counter = 0;

                for(Pet p : shelter.getPets()){
                    if (p.getHealth() == 0){
                        counter++;
                    }
                }

                if (counter == shelter.getPets().size()){
                    System.out.println("All pets are dead!");
                    allPetsAreDead = true;
                }
            }
        }
        }



}
