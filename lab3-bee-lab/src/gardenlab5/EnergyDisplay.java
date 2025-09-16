/*
 * Course: SWE2410
 * Spring 2025
 * Lab 5 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/6/2025
 */
package gardenlab5;

import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Energy Purpose: Class representing the energy display for a bee.
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/13/2025 11:22 AM
 */
public class EnergyDisplay {
    private static final double ONE_HUNDRED_PERCENT = 100.0;
    private AbstractBee bee;
    private ProgressBar energyBar;
    private Label energyLabel;

    /**
     * Constructor for the EnergyDisplay class.
     * @param bee The bee whose energy level is displayed.
     */
    public EnergyDisplay(AbstractBee bee) {
        this.bee = bee;
        this.energyLabel = new Label(String.valueOf(bee.energyLevel));
        this.energyBar = new ProgressBar(bee.energyLevel / ONE_HUNDRED_PERCENT);
    }

    /**
     * Updates the energy display based on the bee's current energy level.
     */
    public void updateDisplay() {
        energyBar.setProgress(bee.energyLevel / ONE_HUNDRED_PERCENT);
        energyLabel.setText(String.valueOf(bee.energyLevel));
    }

    public ProgressBar getEnergyBar() {
        return energyBar;
    }

    public Label getEnergyLabel() {
        return energyLabel;
    }
}
