# Store rewards and delivery calculator

[![Build and tests](https://github.com/Naveenmengani/store-rewards-delivery-calculator/actions/workflows/checks.yml/badge.svg?branch=main)](https://github.com/Naveenmengani/store-rewards-delivery-calculator/actions/workflows/checks.yml)

A Java console exercise in implementing two interfaces with one customer record.
Enter a name, phone, street, bill amount and distance in whole kilometres.
The program prints a receipt locally and does not store customer data.

| Input | Rule |
| --- | --- |
| Bill below 250 | No points |
| Bill of 250 or more | One tenth of the bill in points |
| Distance below 15 km | 2 per km |
| 15 through 25 km | 5 per km |
| Above 25 km | 8 per km |

For a bill of 500 and a distance of 18 km, the result is **50 points** and a **90 delivery charge**.

### Example receipt for a 500 bill and an 18 km trip

```text
Asha Rao | 0000000000 | Park Lane
Bonus points = 50.00
Delivery charge = 90.00
```

## Run with JDK 21

```sh
mkdir -p out
javac -d out src/*.java test/Checks.java
java -ea -cp out Checks
java -cp out UserInterface
```

## Verified builds

GitHub Actions compiles the application and runs the [checks](test/Checks.java). Run the extracted JAR with `java -jar store-rewards.jar` on Java 21. Open the [latest successful main run](https://github.com/Naveenmengani/store-rewards-delivery-calculator/actions/workflows/checks.yml?query=branch%3Amain+is%3Asuccess) while signed in to GitHub. Build downloads expire after seven days.
