import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ClinicManager manager = new ClinicManager();



        try {
            manager.loadFromFile();
            System.out.println("Data loaded from file.\n");
        } catch (Exception e) {
            System.out.println("Error loading data from file.\n");
        }

        boolean running;
        while (true) {
            System.out.println("Welcome to the Pet Clinic! ");
            System.out.println("1. Add a pet");
            System.out.println("2. Delete a pet");
            System.out.println("3. Modify Pet details");
            System.out.println("4. View all pets");
            System.out.println("5. Search for a pet");
            System.out.println("6. Report");
            System.out.println("7. Save and Exit");
            System.out.println("Enter your choice: ");

            int choice = scan.nextInt();
            scan.nextLine();


            switch (choice) {
                case 1: {
                    String type;
                    while (true) {
                    System.out.println("Cat/Dog:");
                    type = scan.nextLine().trim();

                    if (type.equalsIgnoreCase("Cat") || type.equalsIgnoreCase("Dog")) {
                    break;
                    } else {
                        System.out.println("Please enter a valid type, 'Cat', or 'Dog' ");
                    }
                    }

                    String name;
                    while (true) {
                    System.out.println("Enter Name: ");
                    name = scan.nextLine().trim();
                    if (!name.isEmpty()) {
                        break;
                    } else {
                        System.out.println("Name cannot be empty. Enter a valid name please ");
                    }
                    }

                    String breed;
                    while (true) {
                    System.out.println("Enter Breed: ");
                    breed = scan.nextLine().trim();
                    if (!breed.isEmpty()) {
                    break;
                    } else {
                        System.out.println("Breed cannot be empty. Enter a valid breed please ");
                    }
                    }


                    int age = 0;
                    while (true){
                    System.out.println("Enter Age: ");
                    String ageInput = scan.nextLine();

                    try {
                    age = Integer.parseInt(ageInput);
                    if (age < 0) {
                    System.out.println("Please enter a positive integer");
                    } else {
                        break;
                    }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a valid integer");
                    }
                    }


                    String colour;
                    while (true) {
                        System.out.println("Enter Colour: ");
                        colour = scan.nextLine().trim();
                        if (!colour.isEmpty()) {
                            break;
                        } else {
                            System.out.println("Colour cannot be empty. Enter a valid colour please ");
                        }
                    }


                    System.out.println("Enter pet Weight (e.g., 12 or 12kg): ");
                    String weightInput = scan.nextLine().trim();
                    weightInput = weightInput.toLowerCase().replace("kg", "").trim();

                    double weight = 0;
                    try {
                        weight = Double.parseDouble(weightInput);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid weight entered.");
                    }

                    if (type.equalsIgnoreCase("Cat")) {
                        manager.addPet(new Cat(name, age, colour, weight, breed));
                    } else if (type.equalsIgnoreCase("Dog")) {
                        manager.addPet(new Dog(name, age, colour, weight, breed));
                    } else {
                        System.out.println("Invalid pet type");
                    }
                    break;
                }

                case 2: {
                    System.out.println("Enter pet name to delete: ");
                    String name = scan.nextLine();
                    manager.deletePet(name);
                    break;
                }

                case 3: {
                    System.out.println("Enter pet name to modify: ");
                    String name = scan.nextLine();

                    System.out.println("New name: ");
                    String newName = scan.nextLine();

                    System.out.println("New breed: ");
                    String newBreed = scan.nextLine();

                    System.out.println("New age: ");
                    int newAge = scan.nextInt();
                    scan.nextLine();

                    System.out.println("New colour: ");
                    String newColour = scan.nextLine();

                    System.out.println("New weight: ");
                    double newWeight = scan.nextDouble();
                    scan.nextLine();

                    System.out.println("Type (Cat or Dog): ");
                    String type = scan.nextLine();

                    if (type.equalsIgnoreCase("Cat")) {
                        manager.modifyPet(name, new Cat(newName, newAge, newColour, newWeight, newBreed));
                    } else if (type.equalsIgnoreCase("Dog")) {
                        manager.modifyPet(name, new Dog(newName, newAge, newColour, newWeight, newBreed));
                    } else {
                        System.out.println("Invalid pet type");
                    }
                    break;
                }

                case 4: {
                    manager.viewAllPets();
                    break;
                }

                case 5: {
                    System.out.println("Enter pet name to search: ");
                    String nameToSearch = scan.nextLine();
                    manager.searchPet(nameToSearch);
                    break;
                }

                case 6: {
                    manager.report();
                    break;
                }

                case 7: {
                    try {
                        manager.saveToFile();
                        System.out.println("Saved!");
                    } catch (Exception e) {
                        System.out.println("Error saving file!");
                    }
                    running = false;
                    break;
                }

                default: {
                    System.out.println("Invalid choice");
                    break;
                }
            }

        }
        }

    }


