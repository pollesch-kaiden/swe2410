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
public class SaveCommand extends CalculatorCommand {
    private String previousMemory;

    public SaveCommand(Calculator c) {
        super(c);
    }

    public void execute() {
        previousMemory = calculator.getMemory();
        calculator.saveToMemory();
    }

    public void unexecute() {
        calculator.setMemory(previousMemory);
    }
}
