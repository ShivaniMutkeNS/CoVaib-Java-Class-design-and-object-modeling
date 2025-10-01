import java.util.List;

public class CovarianceContravarianceDemo {
    public static void main(String[] args) {
        // Create some animals
        Dog dog1 = new Dog("Buddy", 3, "Golden Retriever");
        Dog dog2 = new Dog("Max", 2, "German Shepherd");
        Cat cat1 = new Cat("Whiskers", 5, true);
        Cat cat2 = new Cat("Mittens", 2, false);

        // Demonstrate covariant return types with DogShelter
        System.out.println("=== Dog Shelter Example ===");
        DogShelter dogShelter = new DogShelter();
        dogShelter.addDog(dog1);
        dogShelter.addDog(dog2);
        
        // Covariant return: getAnimal() returns Dog, not just Animal
        Dog firstDog = dogShelter.getAnimal(0);
        System.out.println("First dog: " + firstDog);
        firstDog.fetch();  // Can call Dog-specific methods

        // Demonstrate contravariance with AnimalShelter
        System.out.println("\n=== Animal Shelter Example ===");
        AnimalShelter animalShelter = new AnimalShelter();
        
        // Contravariant parameter: can add Dog or Cat to List<Animal>
        animalShelter.addAnimal(dog1);
        animalShelter.addAnimal(cat1);
        animalShelter.addAnimal(cat2);
        
        animalShelter.listAllAnimals();

        // Demonstrate generic type safety
        System.out.println("\n=== Type-Safe Retrieval ===");
        List<Cat> cats = animalShelter.getAnimalsOfType(Cat.class);
        System.out.println("All cats:");
        for (Cat cat : cats) {
            cat.scratch();  // Can call Cat-specific methods
        }

        // Show that we can't add Cat to DogShelter (type safety)
        try {
            // This would cause a compilation error if uncommented
            // dogShelter.addDog(cat1);  // Compile-time error
            System.out.println("\nNote: Uncommenting the line above would cause a compilation error");
            System.out.println("      because Cat cannot be added to DogShelter.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
