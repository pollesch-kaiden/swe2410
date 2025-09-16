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
public class EnterCommand extends CalculatorCommand {
    private String previousDisplay;
    private String previousAccumulator;
    private boolean previousNewNumber;

    public EnterCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousDisplay = calculator.getDisplay();
        previousAccumulator = calculator.getAccumulator();
        previousNewNumber = calculator.getNewNumber();
        calculator.enter();
    }

    public void unexecute() {
        calculator.setDisplay(previousDisplay);
        calculator.setAccumulator(previousAccumulator);
        calculator.setReadyForNewNumber(previousNewNumber);
    }
}
