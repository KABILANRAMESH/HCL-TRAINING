# Assignment 10 - SOLID and Design Patterns

A standalone Java example based on a Hospital OPD appointment workflow.

## Concepts covered
1. Single Responsibility Principle (SRP) refactoring.
2. Strategy pattern with email and SMS notification implementations.
3. Constructor injection and dependency on abstractions.
4. Factory, Adapter, Repository, and Builder pattern use cases.
5. Class diagram and design rationale.

## Run
Requires JDK 17 or later.

From this folder, compile and run:

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.hospital.opd.Main
```

On Windows PowerShell, use:

```powershell
$files = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out com.hospital.opd.Main
```

The repository and external SMS gateway are simple demonstrations; they print output rather than connecting to a real database or SMS provider.
