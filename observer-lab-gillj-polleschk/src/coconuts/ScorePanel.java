/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * ScorePanel
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * ScorePanel purpose: Displays game statistics (coconuts destroyed, hit beach)
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class ScorePanel implements Observer {
    @FXML
    private Label coconutsShotDown;
    @FXML
    private Label coconutsHitBeach;

    private int destroyed = 0;
    private int hitBeach = 0;

    public ScorePanel(Sky sky) {
        sky.getHitEventSubject().attach(this);
    }

    @Override
    public void update(String event, int value) {
        if (event.equals("coconutDestroyed")) {
            destroyed += value;
        } else if (event.equals("coconutHitBeach")) {
            hitBeach += value;
        }
        updateLabels();
    }

    private void updateLabels() {
        coconutsShotDown.setText("Coconuts Shot Down: " + destroyed);
        coconutsHitBeach.setText("Coconuts Hit Beach: " + hitBeach);
    }
}
