public class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public String getBreed() { return breed; }
    
    @Override
    public void makeSound() {
        System.out.println("Woof! Woof!");
    }
    
    public void fetch() {
        System.out.println(getName() + " is fetching the ball!");
    }
    
    @Override
    public String toString() {
        return String.format("Dog [%s, Breed: %s]", super.toString(), breed);
    }
}
