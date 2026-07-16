package com.example.policy.controller;


import com.example.policy.service.ProposalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/reference-master")
public class ReferenceMasterController {
    private final ProposalService proposalService;

    public ReferenceMasterController(ProposalService proposalService) {
        this.proposalService = proposalService;
    }

    @GetMapping("/{category}")
    public ResponseEntity<?> getReferenceData(@PathVariable String category) {
        // Mapping matches the requirement to return predefined reference data
        if ("policy-terms".equalsIgnoreCase(category)) {
            return ResponseEntity.ok(proposalService.getValidTerms());
        } else if ("payment-frequencies".equalsIgnoreCase(category)) {
            return ResponseEntity.ok(proposalService.getValidFrequencies());
        }
        return ResponseEntity.notFound().build();
    }



}
