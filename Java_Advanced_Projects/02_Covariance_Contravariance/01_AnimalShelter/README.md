# Animal Shelter - Covariance and Contravariance Demo

This project demonstrates covariance and contravariance in Java using an animal shelter system as an example.

## Key Concepts Demonstrated

1. **Covariant Return Types**
   - Subclass methods can return a more specific type than the superclass method
   - Example: `DogShelter.getAnimal()` returns `Dog` instead of `Animal`

2. **Contravariant Parameters**
   - Methods can accept more general parameter types in subclasses
   - Example: `DogShelter.addDog()` accepts any `Dog` object

3. **Bounded Type Parameters**
   - Using generics with upper bounds for type safety
   - Example: `getAnimalsOfType(Class<T>)` method

## How to Run

1. Compile all Java files:
   ```
   javac *.java
   ```

2. Run the demo:
   ```
   java CovarianceContravarianceDemo
   ```

## Expected Output

The program will demonstrate:
1. Covariant return types with DogShelter
2. Contravariant parameters when adding animals
3. Type-safe retrieval of specific animal types
4. Compile-time type safety checks

## Key Classes

- `Animal`: Base class for all animals
- `Dog`: Extends Animal with dog-specific behavior
- `Cat`: Extends Animal with cat-specific behavior
- `AnimalShelter`: Manages a collection of animals
- `DogShelter`: Specialized shelter for dogs, demonstrating covariance
- `CovarianceContravarianceDemo`: Main class with example usage
