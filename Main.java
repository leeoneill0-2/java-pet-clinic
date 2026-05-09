public class Dog extends Pet{
    private String breed;

    // Constructor for Dog that calls the superclass constructor and initializes breed
    public Dog(String name, int age, String colour, double weight, String breed) {
        super(name, age, colour, weight);
        this.breed = breed;
    }


    // Implement methods from Pet
    public String getBreed() {
        return breed;
    }

    public String getType() {
        return "Dog";
    }

    // This returns dog noise along with description
    public String speak() {
        return "Woof! I am " + name + ", a " + age + " year old " + breed;
    }
}
