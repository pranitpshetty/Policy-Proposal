package com.example.policy.controller;



import com.example.policy.model.AuditRecord;
import com.example.policy.model.Proposal;
import com.example.policy.service.ProposalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proposals")
public class ProposalController {
    private final ProposalService proposalService;

    //construtor
    public ProposalController(ProposalService proposalService) {
        this.proposalService = proposalService;
    }


    @PostMapping
    public ResponseEntity<Proposal> createProposal(@RequestBody Proposal proposal) {
        Proposal createdProposal = proposalService.createProposal(proposal);
        return ResponseEntity.ok(createdProposal);
    }


    @PostMapping("/{id}/submit")
    public ResponseEntity<Proposal> submitProposal(@PathVariable Long id) {
        Proposal submittedProposal = proposalService.submitProposal(id);
        return ResponseEntity.ok(submittedProposal);
    }


    @GetMapping
    public ResponseEntity<List<Proposal>> getAllProposals() {
        List<Proposal> proposals = proposalService.getAllProposals();
        return ResponseEntity.ok(proposals);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Proposal> getProposalById(@PathVariable Long id) {
        Proposal proposal = proposalService.getProposalById(id);
        return ResponseEntity.ok(proposal);
    }


    @GetMapping("/audits")
    public ResponseEntity<List<AuditRecord>> getAllAudits(@RequestParam(required = false) Long proposalId) {
        List<AuditRecord> audits = proposalService.getAllAudits();
        return ResponseEntity.ok(audits);
   }
    @GetMapping("/audits/{proposalId}")
    public ResponseEntity<List<AuditRecord>> getAudits(@PathVariable Long proposalId) {
        return ResponseEntity.ok(proposalService.getAuditsByProposalId(proposalId));
    }

}
