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
public class RecallCommand extends CalculatorCommand {
    private String previousDisplay;
    private String previousAccumulator;
    private boolean previousNewNumber;

    public RecallCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousAccumulator = calculator.getAccumulator();
        previousDisplay = calculator.getDisplay();
        previousNewNumber = calculator.getNewNumber();
        calculator.recallFromMemory();
    }

    public void unexecute() {
        calculator.setAccumulator(previousAccumulator);
        calculator.setDisplay(previousDisplay);
        calculator.setReadyForNewNumber(previousNewNumber);
    }
}
