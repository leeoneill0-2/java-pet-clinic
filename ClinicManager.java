public class Cat extends Pet {
    private String breed;


    public Cat(String name, int age, String colour, double weight, String breed) {
        super(name, age, colour, weight);
        this.breed = breed;
    }


    public String getBreed() {
        return breed;
    }

    public String getType() {
        return "Cat";

    }

    public String speak() {
        return "Miaow! I am " + name + ", a " + age + " years old " + breed;
    }

    }


