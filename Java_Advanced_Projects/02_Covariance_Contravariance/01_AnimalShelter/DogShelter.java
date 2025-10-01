import java.util.List;

public class DogShelter extends AnimalShelter {
    // Covariant return type - more specific return type than the parent class
    @Override
    public Dog getAnimal(int index) {
        return (Dog) super.getAnimal(index);
    }

    // Contravariant parameter - more general parameter type than the parent class
    public void addDog(Dog dog) {
        super.addAnimal(dog);
    }

    // Get all dogs using the generic method from parent
    public List<Dog> getAllDogs() {
        return getAnimalsOfType(Dog.class);
    }
}
