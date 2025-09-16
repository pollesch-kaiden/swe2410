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
public class ClearCommand extends CalculatorCommand {
    private String previousValue;
    private String previousAccumulator;
    private String previousMemory;

    public ClearCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousAccumulator = calculator.getAccumulator();
        previousValue = calculator.getDisplay();
        previousMemory = calculator.getMemory();
        calculator.clear();
    }

    public void unexecute() {
        calculator.setAccumulator(previousAccumulator);
        calculator.setDisplay(previousValue);
        calculator.setMemory(previousMemory);
    }
}
