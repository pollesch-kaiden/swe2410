/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * File header contains class GUIHandler
 * Name: Team 5
 * Created 5/1/2025
 */
package ChainOfResponsibility;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import java.util.HashMap;
import java.util.Map;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Class GUIHandler Purpose: This will handle the interactions between the GUI and the program
 *
 * @author palaciosn & polleschk
 * SWE2410-121 Laboratory Assignment #2 Page 2 of 3
 * @version created on 5/1/2025 11:34 AM
 */
public class GUIHandler {
    @FXML
    private MenuButton roleSelector;
    @FXML
    private Label statusLabel, kernStatusLabel, campusStatusLabel;
    @FXML
    private Button classroomButton, rosieButton, teacherOfficeButton, custodialClosetButton, conferenceRoomButton, auditoriumButton;
    @FXML
    private Button campusClassroomButton, nurseLabButton, campusTeacherOfficeButton, campusCustodialClosetButton, campusConferenceRoomButton, campusCafeteriaButton;
    @FXML
    private Button gymButton, esportsButton, staffOfficeButton, kernCustodialClosetButton, fieldHouseButton, testingCenterButton;
    @FXML
    private TabPane tabPane;

    private AccessHandler handlerChain;
    private String currentRole;
    private Map<Button, RoomInfo> buttonRoomMap = new HashMap<>();

    /**
     * This method is called when the GUI is initialized.
     * It sets up the chain of responsibility and initializes the role selector.
     */
    @FXML
    public void initialize() {
        // Setup the chain of responsibility
        AccessHandler studentHandler = new StudentHandler(this);
        AccessHandler teacherHandler = new TeacherHandler(this);
        AccessHandler custodianHandler = new CustodianHandler(this);
        AccessHandler publicSafetyHandler = new PublicSafetyHandler(this);

        studentHandler.setNextHandler(teacherHandler);
        teacherHandler.setNextHandler(custodianHandler);
        custodianHandler.setNextHandler(publicSafetyHandler);

        handlerChain = studentHandler;

        // Setup role selection
        if (roleSelector != null) {
            roleSelector.getItems().forEach(item -> {
                item.setOnAction(event -> {
                    currentRole = item.getText();
                    roleSelector.setText(currentRole);

                    if (currentRole == null || currentRole.isEmpty()) {
                        setStatusLabel("No role specified", "yellow");
                    } else {
                        setStatusLabel("Role changed to: " + currentRole, "black");
                    }
                });
            });
        } else {
            setStatusLabel("Role selector is not initialized", "red");
        }
        // Add a listener to update status labels based on the selected tab
        tabPane.getSelectionModel().selectedItemProperty().addListener((observable, oldTab, newTab) -> {
            if (newTab.getText().equals("Campus Center")) {
                setStatusLabel("Campus Center tab is active", "blue");
            } else if (newTab.getText().equals("Kern Center")) {
                setStatusLabel("Kern Center tab is active", "blue");
            } else if (newTab.getText().equals("Dierks Computational Hall ")) {
                setStatusLabel("Dierks Computational Hall tab is active", "blue");
            }
        });

        // Delay setupButtonMappings until the scene is fully initialized
        setupSpecificButtonHandlers();
    }


    private void setupSpecificButtonHandlers() {
        // Map each button to its corresponding room
        buttonRoomMap.put(classroomButton, new RoomInfo("SFC101", "Classroom"));
        buttonRoomMap.put(rosieButton, new RoomInfo("F102", "Rosie"));
        buttonRoomMap.put(teacherOfficeButton, new RoomInfo("F201", "Teacher Office"));
        buttonRoomMap.put(custodialClosetButton, new RoomInfo("C301", "Custodial Closet"));
        buttonRoomMap.put(conferenceRoomButton, new RoomInfo("FC401", "Conference Room"));
        buttonRoomMap.put(auditoriumButton, new RoomInfo("SFC501", "NVIDIA Auditorium"));

        buttonRoomMap.put(campusClassroomButton, new RoomInfo("SFC101", "Campus Classroom"));
        buttonRoomMap.put(nurseLabButton, new RoomInfo("FC102", "Nurse Lab"));
        buttonRoomMap.put(campusTeacherOfficeButton, new RoomInfo("FC201", "Campus Teacher Office"));
        buttonRoomMap.put(campusCustodialClosetButton, new RoomInfo("C301", "Campus Custodial Closet"));
        buttonRoomMap.put(campusConferenceRoomButton, new RoomInfo("FC401", "Campus Conference Room"));
        buttonRoomMap.put(campusCafeteriaButton, new RoomInfo("SFC501", "Campus Cafeteria"));

        buttonRoomMap.put(gymButton, new RoomInfo("SFC101", "Gym"));
        buttonRoomMap.put(esportsButton, new RoomInfo("SFC102", "ESports"));
        buttonRoomMap.put(staffOfficeButton, new RoomInfo("F201", "Staff Office"));
        buttonRoomMap.put(kernCustodialClosetButton, new RoomInfo("C301", "Kern Custodial Closet"));
        buttonRoomMap.put(fieldHouseButton, new RoomInfo("SFC401", "Field House"));
        buttonRoomMap.put(testingCenterButton, new RoomInfo("SFC501", "Testing Center"));

        // Assign event handlers to each button
        buttonRoomMap.forEach((button, roomInfo) ->
                button.setOnAction(event -> processRoomAccess(roomInfo))
        );
    }

    private void processRoomAccess(RoomInfo roomInfo) {
        // Create request based on current role
        AccessRequest request = new AccessRequest(roomInfo.roomId, roomInfo.roomName, currentRole);

        // Process the request through the chain
        handlerChain.handleRequest(request);
    }

    // Helper class to store room information
    private static class RoomInfo {
        String roomId;
        String roomName;

        RoomInfo(String roomId, String roomName) {
            this.roomId = roomId;
            this.roomName = roomName;
        }
    }

    /**
     * This method sets the status label text and color.
     *
     * @param label The text to display on the status label.
     * @param statusLabelColor The color of the status label text.
     */
    public void setStatusLabel(String label, String statusLabelColor) {
        this.statusLabel.setText(label);
        this.kernStatusLabel.setText(label);
        this.campusStatusLabel.setText(label);

        switch (statusLabelColor.toLowerCase()) {
            case "red":
                this.statusLabel.setTextFill(Color.RED);
                this.kernStatusLabel.setTextFill(Color.RED);
                this.campusStatusLabel.setTextFill(Color.RED);
                break;
            case "yellow":
                this.statusLabel.setTextFill(Color.YELLOW);
                this.kernStatusLabel.setTextFill(Color.YELLOW);
                this.campusStatusLabel.setTextFill(Color.YELLOW);
                break;
            case "green":
                this.statusLabel.setTextFill(Color.GREEN);
                this.kernStatusLabel.setTextFill(Color.GREEN);
                this.campusStatusLabel.setTextFill(Color.GREEN);
                break;
            case "blue":
                this.statusLabel.setTextFill(Color.BLUE);
                this.kernStatusLabel.setTextFill(Color.BLUE);
                this.campusStatusLabel.setTextFill(Color.BLUE);
                break;
            default:
                this.statusLabel.setTextFill(Color.BLACK);
                this.kernStatusLabel.setTextFill(Color.BLACK);
                this.campusStatusLabel.setTextFill(Color.BLACK);
                break;
        }
    }
}