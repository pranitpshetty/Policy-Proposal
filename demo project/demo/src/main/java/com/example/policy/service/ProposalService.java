package com.example.policy.service;
import com.example.policy.exception.BusinessValidationException;
import com.example.policy.model.AuditRecord;
import com.example.policy.model.Customer;
import com.example.policy.model.Proposal;
import com.example.policy.repository.AuditRepository;
import com.example.policy.repository.CustomerRepository;
import com.example.policy.repository.ProposalRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class ProposalService {
    private final ProposalRepository proposalRepository;
    private final CustomerRepository customerRepository;
    private final AuditRepository auditRepository;

    private final List<Integer> validTerms = Arrays.asList(10, 15, 20, 25, 30);
    private final List<String> validFrequencies = Arrays.asList("MONTHLY", "QUARTERLY", "HALF-YEARLY", "YEARLY");

    public ProposalService(ProposalRepository proposalRepository,
                           CustomerRepository customerRepository,
                           AuditRepository auditRepository) {
        this.proposalRepository = proposalRepository;
        this.customerRepository = customerRepository;
        this.auditRepository = auditRepository;
    }

    public List<Integer> getValidTerms() {
        return validTerms;
    }

    public List<String> getValidFrequencies() {
        return validFrequencies;
    }

    public Proposal createProposal(Proposal proposal) {
        customerRepository.findById(proposal.getCustomerId())
                .orElseThrow(() -> new BusinessValidationException("Customer not found with ID: " + proposal.getCustomerId()));

        proposal.setStatus("PENDING");
        proposal.setPolicyNumber(null);

        Proposal savedProposal = proposalRepository.save(proposal);
        logAudit(savedProposal,"CREATION"); // Updated to pass the proposal object
        return savedProposal;
    }

    public Proposal submitProposal(Long proposalId) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new BusinessValidationException("Proposal not found with ID: " + proposalId));

        if ("SUBMITTED".equals(proposal.getStatus())) {
            throw new BusinessValidationException("Proposal is already submitted.");
        }

        Customer customer = customerRepository.findById(proposal.getCustomerId())
                .orElseThrow(() -> new BusinessValidationException("Associated customer not found."));

        runBusinessValidations(proposal, customer);

        proposal.setStatus("SUBMITTED");
        proposal.setPolicyNumber("POL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());

        Proposal finalizedProposal = proposalRepository.save(proposal);
        logAudit(finalizedProposal,"SUBMISSION"); // Updated to pass the proposal object

        return finalizedProposal;
    }

    public List<Proposal> getAllProposals() {
        return proposalRepository.findAll();
    }

    public Proposal getProposalById(Long id) {
        return proposalRepository.findById(id)
                .orElseThrow(() -> new BusinessValidationException("Proposal not found with ID: " + id));
    }

    public List<AuditRecord> getAllAudits() {
        return auditRepository.findAll();
    }

    private void runBusinessValidations(Proposal proposal, Customer customer) {

        if (customer.getAge() < 18 || customer.getAge() > 65) {
            throw new BusinessValidationException("Customer age must be between 18 and 65 years.");
        }
        if (!validTerms.contains(proposal.getPolicyTerm())) {
            throw new BusinessValidationException("Invalid policy term. Allowed: 10, 15, 20, 25, 30 years.");
        }
        if (proposal.getPaymentFrequency() == null || !validFrequencies.contains(proposal.getPaymentFrequency().toUpperCase())) {
            throw new BusinessValidationException("Invalid payment frequency. Must exist in the Reference Master.");
        }

        if (proposal.getSumAssured() < 100000 || proposal.getSumAssured() > 50000000) {
            throw new BusinessValidationException("Sum Assured must be between Rs. 1,00,000 and Rs. 5,00,00,000.");
        }

        if (proposal.getAnnualPremium() < 5000) {
            throw new BusinessValidationException("Minimum Annual Premium must be Rs. 5,000.");
        }

        if (proposal.getAnnualPremium() > 50000) {
            if (customer.getPan() == null || customer.getPan().trim().isEmpty()) {
                throw new BusinessValidationException("PAN card is mandatory if Annual Premium exceeds Rs. 50,000.");
            }
        }

        if (proposal.getNomineeName() == null || proposal.getNomineeName().trim().isEmpty()) {
            throw new BusinessValidationException("Nominee name is mandatory.");
        }
        if (proposal.getNomineeName().trim().equalsIgnoreCase(customer.getName().trim())) {
            throw new BusinessValidationException("Nominee cannot be the same person as the customer.");
        }
    }

    private void logAudit(Proposal proposal,String action) {
        AuditRecord record = new AuditRecord();
       // record.setId(proposal.getId());
        record.setCustomerId(proposal.getCustomerId());
        record.setPolicyTerm(proposal.getPolicyTerm());
        record.setProposalId(proposal.getId());
        record.setSumAssured(proposal.getSumAssured());
        record.setAnnualPremium(proposal.getAnnualPremium());
        record.setNomineeName(proposal.getNomineeName());
        record.setStatus(proposal.getStatus());
        record.setPolicyNumber(proposal.getPolicyNumber());
        record.setPaymentFrequency(proposal.getPaymentFrequency());
        record.setAction(action);
        record.setTimestamp(LocalDateTime.now());


        auditRepository.save(record);
    }

    public List<AuditRecord> getAuditsByProposalId(Long proposalId) {
        return auditRepository.findAll().stream()
                .filter(audit -> audit.getProposalId().equals(proposalId))
                .toList();
    }
}
