/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * BeachController
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * BeachController Base class for all game objects (positioning, rendering)
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class BeachController implements Observer {

    /**
     * Time between calls to step() (ms)
     */
    private static final double MILLISECONDS_PER_STEP = 1000.0 / 30;
    private Timeline coconutTimeline;
    private boolean started = false;

    @FXML
    private Pane skyPane;
    @FXML
    private Pane theBeach;
    private Sky theSky;
    @FXML
    private Label coconutsShotDown;
    @FXML
    private Label coconutsHitBeach;

    private int coconutsShotDownCount = 0;
    private int coconutsHitBeachCount = 0;

    @FXML
    public void initialize() {
        theSky = new Sky((int) (skyPane.getPrefHeight() - theBeach.getPrefHeight()),
                (int) (skyPane.getPrefWidth()), skyPane);
        theSky.getHitEventSubject().attach(this);

        skyPane.setFocusTraversable(true);

        coconutTimeline = new Timeline(new KeyFrame(Duration.millis(MILLISECONDS_PER_STEP), (e) -> {
            theSky.tryDropCoconut();
            theSky.advanceOneTick();
            if (theSky.done())
                coconutTimeline.pause();
        }));
        coconutTimeline.setCycleCount(Timeline.INDEFINITE);
    }

    @FXML
    public void updateLabels() {
        coconutsShotDown.setText(String.valueOf(coconutsShotDownCount));
        coconutsHitBeach.setText(String.valueOf(coconutsHitBeachCount));
    }

    @FXML
    public void onKeyPressed(KeyEvent keyEvent) {
        if (keyEvent.getCode() == KeyCode.RIGHT && !theSky.done()) {
            theSky.getCrab().crawl(20);
        } else if (keyEvent.getCode() == KeyCode.LEFT && !theSky.done()) {
            theSky.getCrab().crawl(-20);
        } else if (keyEvent.getCode() == KeyCode.SPACE) {
            if (!started) {
                coconutTimeline.play();
                started = true;
            } else {
                coconutTimeline.pause();
                started = false;
            }
        } else if (keyEvent.getCode() == KeyCode.UP && !theSky.done() && theSky.getCrab() != null) {
            if (started) {
                theSky.shootLaser();
            }
        }
    }

    @Override
    public void update(String event, int value) {
        switch (event) {
            case "coconutDestroyed":
                coconutsShotDownCount += value;
                break;
            case "coconutHitBeach":
                coconutsHitBeachCount += value;
                break;
            case "crabHit":
                theSky.stopGeneratingCoconuts();
                break;
        }
        updateLabels();
    }
}
