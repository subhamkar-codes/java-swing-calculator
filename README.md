# Java Swing Calculator

A desktop calculator written in Java with a Swing GUI. The calculation logic is kept in its own class, separate from the interface, and invalid input is reported through custom exceptions.

## Features

- Addition, subtraction, multiplication, division, modulus and power
- Square root, sign change (±), backspace and clear
- `Ans` button to reuse the last result
- `Hist` button to view every calculation from the current session
- Dark theme with a running expression line above the display
- Custom exceptions for division or modulus by zero, square root of a negative number, and inputs over the allowed limits

## Limits

- Inputs above 100,000 are rejected
- For multiplication, each input must also be 7,000 or less

## Project structure

| File | Purpose |
| --- | --- |
| `SimpleCalculatorGUI.java` | The Swing window, buttons and click handling (contains `main`) |
| `CustomCalculator.java` | The calculation logic, input checks and history |

The four custom exception classes (`CannotDivideByZeroException`, `MaxInputException`, `MaxMultiplierReachedException`, `NegativeNumberException`) are in `CustomCalculator.java`.

## AI assistance

The GUI (`SimpleCalculatorGUI.java`) was made with the help of AI. The calculation logic and custom exceptions in `CustomCalculator.java` are my own work.

## Requirements

JDK 14 or later. The GUI uses switch expressions, which older versions don't support.

## Compile and run

From the folder with the source files:

```bash
javac *.java
java SimpleCalculatorGUI
```

## What I practised

- Building a GUI with Swing: `JFrame`, `JPanel`, `GridLayout`, `BorderLayout`, `JButton`
- Handling button clicks with lambdas
- Writing and catching custom checked exceptions
- Keeping logic (`CustomCalculator`) separate from the interface (`SimpleCalculatorGUI`)
- Switch expressions

## Known limitations

- Nothing yet; this section is for bugs I find and haven't fixed.
