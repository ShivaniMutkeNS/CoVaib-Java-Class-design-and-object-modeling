import java.util.ArrayList;
import java.util.List;

public class AnimalShelter {
    private List<Animal> animals;

    public AnimalShelter() {
        this.animals = new ArrayList<>();
    }

    // Covariant return type example
    public Animal getAnimal(int index) {
        return animals.get(index);
    }

    // Contravariant parameter example
    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    // Method to demonstrate generic type safety
    public <T extends Animal> List<T> getAnimalsOfType(Class<T> type) {
        List<T> result = new ArrayList<>();
        for (Animal animal : animals) {
            if (type.isInstance(animal)) {
                result.add(type.cast(animal));
            }
        }
        return result;
    }

    public void listAllAnimals() {
        System.out.println("\n=== Animals in Shelter ===");
        for (Animal animal : animals) {
            System.out.println(animal);
        }
    }
}
