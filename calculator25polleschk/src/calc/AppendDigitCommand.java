/*
 * Course: SWE2410 - 121
 * Spring 2025
 * Lab 7 - Calculator Lab
 * Name: Kaiden Pollesch
 * Modified: 9/13/2023
 */
package calc;

/**
 * Course: SWE2410 - 121
 * Spring 2025
 *
 * @modifier Kaiden Pollesch
 * SWE2410-121 Laboratory Assignment
 * @version modified on 3/13/2025
 */
public class AppendDigitCommand extends CalculatorCommand {
    private char digit;
    private String previousDisplay;
    private boolean previousNewNumber;

    public AppendDigitCommand(Calculator c, char digit) {
        super(c);
        this.digit = digit;
    }

    public void execute() {
        previousDisplay = calculator.getDisplay();
        previousNewNumber = calculator.getNewNumber();
        calculator.appendDigit(digit);
    }

    public void unexecute() {
        calculator.setDisplay(previousDisplay);
        calculator.setReadyForNewNumber(previousNewNumber);
    }
}
