import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// --- Custom Exceptions ---
class CannotDivideByZeroException extends Exception {
    @Override
    public String toString() {
        return "Cannot divide or take modulus by 0.";
    }
}

class MaxInputException extends Exception {
    @Override
    public String toString() {
        return "Input cannot exceed 100,000.";
    }
}

class MaxMultiplierReachedException extends Exception {
    @Override
    public String toString() {
        return "Multiplier inputs cannot exceed 7,000.";
    }
}

class NegativeNumberException extends Exception {
    @Override
    public String toString() {
        return "Cannot take square root of a negative number.";
    }
}

// --- Calculator Logic ---
class CustomCalculator {
    private final List<String> history = new ArrayList<>();
    private double lastResult = 0;

    private void validateInputs(double... numbers) throws MaxInputException {
        for (double num : numbers) {
            if (num > 100000) {
                throw new MaxInputException();
            }
        }
    }

    public double add(double a, double b) throws MaxInputException {
        validateInputs(a, b);
        lastResult = a + b;
        history.add(formatNum(a) + " + " + formatNum(b) + " = " + formatNum(lastResult));
        return lastResult;
    }

    public double sub(double a, double b) throws MaxInputException {
        validateInputs(a, b);
        lastResult = a - b;
        history.add(formatNum(a) + " - " + formatNum(b) + " = " + formatNum(lastResult));
        return lastResult;
    }

    public double multi(double a, double b) throws MaxInputException, MaxMultiplierReachedException {
        validateInputs(a, b);
        if (a > 7000 || b > 7000) {
            throw new MaxMultiplierReachedException();
        }
        lastResult = a * b;
        history.add(formatNum(a) + " × " + formatNum(b) + " = " + formatNum(lastResult));
        return lastResult;
    }

    public double div(double a, double b) throws MaxInputException, CannotDivideByZeroException {
        validateInputs(a, b);
        if (b == 0) {
            throw new CannotDivideByZeroException();
        }
        lastResult = a / b;
        history.add(formatNum(a) + " ÷ " + formatNum(b) + " = " + formatNum(lastResult));
        return lastResult;
    }

    public double mod(double a, double b) throws MaxInputException, CannotDivideByZeroException {
        validateInputs(a, b);
        if (b == 0) {
            throw new CannotDivideByZeroException();
        }
        lastResult = a % b;
        history.add(formatNum(a) + " % " + formatNum(b) + " = " + formatNum(lastResult));
        return lastResult;
    }

    public double power(double a, double b) throws MaxInputException {
        validateInputs(a, b);
        lastResult = Math.pow(a, b);
        history.add(formatNum(a) + " ^ " + formatNum(b) + " = " + formatNum(lastResult));
        return lastResult;
    }

    public double sqrt(double a) throws MaxInputException, NegativeNumberException {
        validateInputs(a);
        if (a < 0) {
            throw new NegativeNumberException();
        }
        lastResult = Math.sqrt(a);
        history.add("√" + formatNum(a) + " = " + formatNum(lastResult));
        return lastResult;
    }

    public double getLastResult() {
        return lastResult;
    }

    public List<String> getHistory() {
        return history;
    }

    public static String formatNum(double val) {
        if (val == (long) val) {
            return String.format("%d", (long) val);
        }
        return String.valueOf(Math.round(val * 100000.0) / 100000.0);
    }
}

