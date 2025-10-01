# Payment Gateway with Type-Safe Covariance

- **Concepts**: Generic processor `PaymentProcessor<T extends Payment>` with covariant history view `List<? extends Payment>`.
- **Run**:
  - Compile: `javac *.java`
  - Execute: `java PaymentDemo`
