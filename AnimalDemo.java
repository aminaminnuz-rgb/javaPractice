abstract class Animal{
    private String species;
    int age;
    protected double weight;
    String color;
    
    Animal(){
        species = "Unknown";
        age =0;
        weight = 0.0;
        color = "unknown";
    }
    Animal(String species, int age, double weight, String color) {
        this.species = species;
        this.age = age;
        this.weight = weight;
        this.color = color;
    }
    Animal(Animal a){
        this.species = a.species;
        this.age = a.age;
        this.weight = a.weight;
        this.color = a.color;
    }
    public String getSpecies(){
        return species;
    }
    abstract void display();

}
class Dog extends Animal{
    String breed;
    String name;
    String owner;

    Dog(String breed, String name, String owner,
        int age, double weight, String color){

            super("Dog", age, weight, color);
            this.breed = breed;
            this.name = name;
            this.owner = owner;

        }
        @Override
        void display(){
            System.out.println("species :"+getSpecies());
            System.out.println("Name:"+name);
            System.out.println("Age     : " + age);
            System.out.println("Breed   : " + breed);
            System.out.println("Weight  : " + weight);
            System.out.println("Color   : " + color);
            System.out.println("Owner   : " + owner);
        }

}
class Cat extends Animal {
    String name;
    String owner;
    String eyeColor;
    double tailLength;

    Cat(String name, String owner, String eyeColor, double tailLength,
        int age, double weight, String color) {
            super("Cat",age, weight, color);
            this.name = name;
            this.owner = owner;
            this.eyeColor = eyeColor;
            this.tailLength = tailLength;
        }
        @Override
        void display() {
               System.out.println("Species    : " + getSpecies());
               System.out.println("Name       : " + name);
               System.out.println("Owner      : " + owner);
               System.out.println("Eye Color  : " + eyeColor);
               System.out.println("Tail Length: " + tailLength);
               System.out.println("Age        : " + age);
               System.out.println("Weight     : " + weight);
               System.out.println("Color      : " + color);
     
    }
}
public class AnimalDemo{
    public static void main(String args[]){
        Animal a1 = new Dog("algeran","Jimmy","mlathii",5,30.3,"white");

        Animal a2 = new Cat("Tommy","hanan","grey",5.3,4,3.5,"brwon");

        a1.display();
        a2.display();


    }
}