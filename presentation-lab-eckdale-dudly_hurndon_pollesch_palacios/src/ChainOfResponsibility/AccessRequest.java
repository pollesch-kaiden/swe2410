/*
 * Course: SWE2410-121
 * Spring 2025
 * Presentation Project
 * Name: Kaiden Pollesch
 * Created 4/8/2025
 */

package ChainOfResponsibility;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class AccessRequest Purpose: Abstract Base Class
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/8/2025 9:08 PM
 */
public class AccessRequest {
    private String room;
    private String roomName;
    private String userRole;

    public AccessRequest(String room, String roomName, String userRole) {
        this.room = room;
        this.roomName = roomName;
        this.userRole = userRole;
    }

    public String getRoom() {
        return room;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }
}