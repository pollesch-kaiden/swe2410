/*
 * Course: SWE2410-121
 * Spring 2025
 * AWS Unicorn Lab
 * Name: Kaiden Pollesch
 * Created 4/10/2025
 */
package com.unicorn.location;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class UnicornLocation Purpose: define the unicorn location
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/10/2025 8:16 PM
 */
public class UnicornLocation {

    private String unicornName;
    private String longitude;
    private String latitude;

    public String getUnicornName() {
        return unicornName;
    }

    public void setUnicornName(String unicornName) {
        this.unicornName = unicornName;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }
}