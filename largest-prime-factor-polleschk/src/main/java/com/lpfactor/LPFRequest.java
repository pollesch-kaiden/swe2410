/*
 * Course: SWE2410-121
 * Spring 2025
 * AWS Unicorn Lab
 * Name: Kaiden Pollesch
 * Created 4/10/2025
 */
package com.lpfactor;

import java.math.BigInteger;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class LPFRequest Purpose: define the LPF
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/10/2025 8:16 PM
 */
public class LPFRequest {

    private BigInteger number;

    /**
     * Default constructor for LPFRequest.
     * This constructor is used when no arguments are provided.
     */
    public LPFRequest() {
    }

    /**
     * Constructor for LPFRequest with BigInteger argument.
     *
     * @param number the number to be set
     */
    public LPFRequest(BigInteger number) {
        this.number = number;
    }

    // Getter for number
    public BigInteger getNumber() {
        return number;
    }

    // Setter for number (takes a String argument)
    public void setNumber(String number) {
        this.number = new BigInteger(number);
    }
}