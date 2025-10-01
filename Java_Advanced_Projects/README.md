# Java Advanced Projects – Index and Quick Run Guide

This repository contains 10 topics with 5 mini-projects each. Every mini-project is runnable with `javac`/`java` from its folder. Below is the index with run commands and expected output highlights.

Note: Paths are kept short to avoid Windows MAX_PATH issues.

## How to Run

- Open a mini-project folder.
- Compile: `javac *.java`
- Run: `java <MainClass>` (see below)

---

## 01. Copy Constructor & Object Cloning

- 01_DeepShallow/ — `EmployeeCloneDemo`
  - Run: `javac *.java && java EmployeeCloneDemo`
  - Expect: Demonstrates shallow vs deep clone. After modifying shallow clone address, both original and clone show changed address; deep clone remains independent.
- 02_Vers/ — `VersDemo`
  - Expect: Version history list grows as content changes are snapshotted via clones.
- 03_Bank/ — `BankDemo`
  - Expect: Base vs cloned account balances differ after what‑if ops; base unchanged.
- 04_Proto/ — `ProtoDemo`
  - Expect: Spawns characters from cloned templates (type/HP/ATK printed).
- 05_SetBkp/ — `SettingsDemo`
  - Expect: Current map changes; backup remains unchanged; unmodifiable view enforced.

Paths:
- `01_CopyConstructor_ObjectCloning/01_DeepShallow/`
- `01_CopyConstructor_ObjectCloning/02_Vers/`
- `01_CopyConstructor_ObjectCloning/03_Bank/`
- `01_CopyConstructor_ObjectCloning/04_Proto/`
- `01_CopyConstructor_ObjectCloning/05_SetBkp/`

---

## 02. Covariance & Contravariance

- 01_AnimalShelter/ — `CovarianceContravarianceDemo`
  - Expect: DogShelter returns `Dog` (covariant). AnimalShelter handles `Dog`/`Cat`. Type-safe retrieval via generics.
- 02_ShapeProcessor/ — `ShapeDemo`
  - Expect: Total area printed; per-circle processing via `Consumer<? super Circle>`.
- 03_PaymentGateway/ — `PaymentDemo`
  - Expect: Processes `CreditPayment` items; history size displayed using covariant view.
- 04_LibraryHandler/ — `LibraryDemo`
  - Expect: Base returns `Book`; SciFiLibrary returns `SciFiBook` (covariant), prints universe.
- 05_EventListeners/ — `EventBusDemo`
  - Expect: Click/Key events routed; handlers print messages using contravariant consumers.

Paths:
- `02_Covariance_Contravariance/01_AnimalShelter/`
- `02_Covariance_Contravariance/02_ShapeProcessor/`
- `02_Covariance_Contravariance/03_PaymentGateway/`
- `02_Covariance_Contravariance/04_LibraryHandler/`
- `02_Covariance_Contravariance/05_EventListeners/`

---

## 03. final, try/finally, finalize

- `03_Final_TryFinally_Finalize/01_ImmutableConfig/ImmutableConfigDemo`
  - Expect: Unmodifiable map; mutation attempts throw `UnsupportedOperationException`.
- `02_ResourceCleanup/ResourceCleanupDemo`
  - Expect: Resource open/use; exception; finally closes resource; program continues.
- `03_FinalizeLogger/FinalizeDemo`
  - Expect: `finalize()` logs (timing not guaranteed); deprecation noted.
- `04_SecureTokenMgr/SecureTokenDemo`
  - Expect: Tokens created; non-printing of secret values; length shown.
- `05_TxnProcessor/TxnProcessorDemo`
  - Expect: Simulated failure; finally triggers rollback; done message.

---

## 04. Immutable Classes & Collections

- `04_Immutable/01_ImmutableAccount/AccountDemo`
  - Expect: New Account instances per operation; history unmodifiable.
- `02_ProductCatalog/CatalogDemo`
  - Expect: Copy-on-write updates; unmodifiable catalog view.
- `03_ConfigManager/ConfigDemo`
  - Expect: Immutable configs with with/without ops; unmodifiable entries.
- `04_VersionedDocs/VersionDemo`
  - Expect: Immutable snapshots per version; version lists are unmodifiable.
- `05_ImmutableCart/CartDemo`
  - Expect: Copy-on-write cart; totals printed; list unmodifiable.

---

## 05. Java String Deep Dive

- `05_String/01_CustomPool/StringPoolDemo`
  - Expect: Reference equality true for interned strings; pool size shown.
- `02_TextSearch/TextSearchDemo`
  - Expect: `indexOf` result; regex positions for "the"; normalized letters output.
- `03_PalAnagram/PalAnagramDemo`
  - Expect: Palindrome true/false; ASCII anagram checks; Unicode anagram check.
- `04_Crypto/CryptoDemo`
  - Expect: Hex cipher; decrypted plaintext equals original.
- `05_Utilities/UtilitiesDemo`
  - Expect: isBlank results; reverse/repeat/join; replaceAll output.

---

## 06. Marker Interfaces

- `06_Marker/01_Serializable/SerializeDemo`
  - Expect: Before/After person with masked password; `person.ser` created.
- `02_CloneableGame/CloneDemo`
  - Expect: Original and clone printed; rename clone only.
- `03_SecurityRoles/SecurityDemo`
  - Expect: Admin access true; user access false.
- `04_Persistence/PersistenceDemo`
  - Expect: Entity saved; lookup returns entity; non-persistable rejected (commented).
- `05_EventFiltering/EventDemo`
  - Expect: [CRITICAL]/[INFO]/[UNKNOWN] routing by marker type.

---

## 07. Serialization vs Cloning

- `07_SerVsClone/01_EmpTransfer/EmpTransferDemo`
  - Expect: Clone modifies address without changing original; serialized payload restored.
- `02_Cache/CacheDemo`
  - Expect: Clone value differs; `cache.ser` created and restored.
- `03_GameState/GameStateDemo`
  - Expect: Clone with modified inventory; serialized save/load restores state.
- `04_Config/ConfigDemo`
  - Expect: Clone port change; serialized bytes sent/received restored.
- `05_Versioning/VersioningDemo`
  - Expect: v1/v2 snapshot restore prints version numbers and restored values.

---

## 08. Singleton Pattern

- `08_Singleton/01_DBPool/DbPoolDemo`
  - Expect: Acquire/release simulated connections; pool size updates.
- `02_Logger/LoggerDemo`
  - Expect: [INFO] and [ERROR] lines from singleton logger.
- `03_ConfigLoader/ConfigLoaderDemo`
  - Expect: env/region printed from eager singleton.
- `04_CacheMgr/CacheManagerDemo`
  - Expect: Cache size and lookups via global singleton.
- `05_GameEngine/GameEngineDemo`
  - Expect: Engine running/tick count; then stopped.

---

## 09. static Keyword

- `09_Static/01_MathUtils/MathUtilsDemo`
  - Expect: gcd/lcm/factorial results.
- `02_StaticBlockLoader/StaticLoaderDemo`
  - Expect: Static init log once; prints CONFIG/STARTUP_TS.
- `03_Counter/CounterDemo`
  - Expect: Instance count via static field.
- `04_StaticCache/StaticCacheDemo`
  - Expect: size and key lookups from static cache.
- `05_StaticFactory/FactoryDemo`
  - Expect: Connection endpoints printed from static factory methods.

---

## 10. super & Constructor Chaining

- `10_Super_Chaining/01_EmployeeManager/EmpMgrDemo`
  - Expect: Employee/Manager printed; default and parametrized constructors.
- `02_Vehicles/VehiclesDemo`
  - Expect: Vehicle/Car/Bike details with chained/super constructors.
- `03_School/SchoolDemo`
  - Expect: Person/Student constructed via chained constructors.
- `04_CustomExceptions/ExceptionDemo`
  - Expect: Custom exception message and cause printed.
- `05_GUIComponents/GuiDemo`
  - Expect: UI component and Button instances with chained initializers.

---

## Tips

- If you encounter Windows path length issues, move the project to a shorter base path (e.g., `C:\Dev\CoVaib`) or enable long paths in Windows settings.
- All demos are designed to be compiled and run independently.
