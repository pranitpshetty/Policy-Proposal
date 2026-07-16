package com.example.policy.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Proposal {
    private Long id;
    private Long customerId;
    private int policyTerm;
    private double sumAssured;
    private double annualPremium;
    private String nomineeName;
    private String status; // Will hold values like "PENDING" or "SUBMITTED"
    private String policyNumber;
    private String paymentFrequency;
}
