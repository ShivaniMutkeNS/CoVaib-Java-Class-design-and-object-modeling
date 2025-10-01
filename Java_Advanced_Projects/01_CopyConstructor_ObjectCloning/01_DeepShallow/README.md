# Deep vs Shallow Clone of Employee Records

This project demonstrates the difference between shallow and deep cloning in Java using an Employee record system as an example.

## Key Concepts Demonstrated

1. **Shallow Cloning**
   - Default behavior of `Object.clone()`
   - Creates a new object but shares references to mutable objects
   - Changes to nested objects affect both original and clone

2. **Deep Cloning**
   - Creates new copies of all objects in the object graph
   - Implemented via `deepClone()` method
   - Changes to nested objects in the clone don't affect the original

3. **Copy Constructor**
   - Alternative approach to object copying
   - Provides more control over the copying process
   - Can be used to implement deep copying

## How to Run

1. Compile all Java files:
   ```
   javac *.java
   ```

2. Run the demo:
   ```
   java EmployeeCloneDemo
   ```

## Expected Output

The program will demonstrate:
1. Shallow clone behavior (changes to nested objects affect the original)
2. Deep clone behavior (changes to nested objects don't affect the original)
3. Copy constructor usage (similar to deep clone)

## Key Classes

- `Employee`: Represents an employee with name, ID, address, and department
- `Address`: Represents a physical address
- `Department`: Represents an employee's department
- `EmployeeCloneDemo`: Main class demonstrating cloning behavior
