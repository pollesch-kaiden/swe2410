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
public class PlusCommand extends CalculatorCommand {
    private String previousValue;
    private String prevAccumulator;

    public PlusCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        prevAccumulator = calculator.getAccumulator();
        previousValue = calculator.getDisplay();
        calculator.plus();
    }

    public void unexecute() {
        calculator.setAccumulator(prevAccumulator);
        calculator.setDisplay(previousValue);
        calculator.setReadyForNewNumber(true);
    }
}
