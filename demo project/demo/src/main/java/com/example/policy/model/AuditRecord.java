package com.example.policy.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class AuditRecord {
    private Long id;
    private Long proposalId;
    private Long customerId;
    private int policyTerm;
    private double sumAssured;
    private double annualPremium;
    private String nomineeName;
    private String status; // pending or submitted values this will hold
    private String policyNumber;
    private String paymentFrequency;
    private String action;
    private LocalDateTime timestamp;

}
