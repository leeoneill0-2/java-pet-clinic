import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class ClinicManager {
    private final String clinicName = "The Clinic";
    private final Pet[] pets = new Pet[10];
    private int petCount = 0;


    public void addPet(Pet pet) {
        if (pet.isValid() && petCount < pets.length){
            pets[petCount++] = pet;
            System.out.println("Pet added successfully.");
        } else {
            System.out.println("Pet not added.");
        }
    }

    public void deletePet(String name) {
        for (int i = 0; i < petCount; i++) {
            if (pets[i] != null && pets [i].getName().equalsIgnoreCase(name)){
                pets[i] = null;
                System.out.println("Pet deleted successfully.");
                return;
            }
        }
        System.out.println("Pet not found.");
    }

    public void modifyPet(String name, Pet newPet) {
        for (int i = 0; i < petCount; i++) {
            if (pets[i] != null && pets[i].getName().equalsIgnoreCase(name)) {
                pets[i] = newPet;
                System.out.println("Pet modified successfully.");
                return;
            }
        }
        System.out.println("Pet not found.");
    }

    public void viewAllPets() {
        for (Pet pet : pets) {
            if (pet != null) {
                System.out.println(pet);
            }
        }
    }

    public void searchPet(String query) {
        for (Pet pet : pets) {
            if (pet != null && (pet.getName().equalsIgnoreCase(query) || pet.getColour().equalsIgnoreCase(query))) {
                System.out.println(pet);
                System.out.println(pet.speak());
                return;
            }
        }
        System.out.println("Pet not found.");
    }

    public void report() {
        int cats = 0, dogs = 0;
        Map<String, Integer> colourCount = new HashMap<>();

        for (Pet pet: pets) {
            if (pet != null) {
                if (pet.getType().equalsIgnoreCase("Cat")) cats++;
                else if (pet.getType().equalsIgnoreCase("Dog")) dogs++;

                colourCount.put(pet.getType(), colourCount.getOrDefault(pet.getType(), 0) + 1);
            }
        }

        String dominantColour = colourCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
        System.out.println("Clinic Name: " + clinicName);
        System.out.println("Total Cats: " + cats);
        System.out.println("Total Dogs: " + dogs);
        System.out.println("Dominant Colour: " + dominantColour);
    }

    public void saveToFile() throws IOException {
        PrintWriter clinicWriter = new PrintWriter("ClinicsDetails.txt");
        clinicWriter.println(clinicName);
        clinicWriter.close();

        PrintWriter petWriter = new PrintWriter("PetDetails.txt");
        for (Pet pet : pets) {
            if (pet != null && pet.isValid()) {
                petWriter.println(pet.toFileString());
            }
        }
        petWriter.close();
    }
    public void loadFromFile() throws IOException {
        BufferedReader clinicReader = new BufferedReader(new FileReader("ClinicsDetails.txt"));
        String line;
        while ((line = clinicReader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 2) {
                String name = parts[0];
                String type = parts[1];
                int age = Integer.parseInt(parts[2]);
                String colour = parts[3];
                double weight = Double.parseDouble(parts[4]);
                String breed = parts[5];
                if (type.equals("Cat")) {
                    addPet(new Cat(name, age, colour, weight, breed));
                } else if (type.equals("Dog")) {
                    addPet(new Dog(name, age, colour, weight, breed));
                }
            }
        }
        clinicReader.close();
    }
}
