public class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }

    public boolean isIndoor() { return isIndoor; }
    
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }
    
    public void scratch() {
        System.out.println(getName() + " is scratching the furniture!");
    }
    
    @Override
    public String toString() {
        return String.format("Cat [%s, Indoor: %b]", 
            super.toString(), isIndoor);
    }
}
