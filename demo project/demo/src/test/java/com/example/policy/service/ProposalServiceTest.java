package com.example.policy.service;

import com.example.policy.exception.BusinessValidationException;
import com.example.policy.model.Customer;
import com.example.policy.model.Proposal;
import com.example.policy.repository.AuditRepository;
import com.example.policy.repository.CustomerRepository;
import com.example.policy.repository.ProposalRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProposalServiceTest {

    @Mock private ProposalRepository proposalRepository;
    @Mock private CustomerRepository customerRepository;
    @Mock private AuditRepository auditRepository;

    @InjectMocks
    private ProposalService proposalService;


    @Test
    void testSubmitProposal_ReturnsProposal() {
        Proposal p = new Proposal(1L, 1L, 10, 200000, 6000, "Jane", "PENDING", null, "YEARLY");
        Customer c = new Customer(1L, "John", 30, "PAN123");

        when(proposalRepository.findById(1L)).thenReturn(Optional.of(p));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));
        when(proposalRepository.save(any(Proposal.class))).thenReturn(p);

        Proposal result = proposalService.submitProposal(1L);

        assertEquals("SUBMITTED", result.getStatus());
        verify(auditRepository, times(1)).save(any());
    }



    @Test
    void testSubmitProposal_InvalidAge_ThrowsException() {
        Proposal p = new Proposal(1L, 1L, 10, 200000, 6000, "Jane", "PENDING", null, "YEARLY");
        Customer c = new Customer(1L, "John", 17, "PAN123");

        when(proposalRepository.findById(1L)).thenReturn(Optional.of(p));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));

        assertThrows(BusinessValidationException.class, () -> proposalService.submitProposal(1L));
    }

    @Test
    void testSubmitProposal_WrongTerm_ThrowsException() {
        Proposal p = new Proposal(1L, 1L, 12, 200000, 6000, "Jane", "PENDING", null, "YEARLY");
        Customer c = new Customer(1L, "John", 30, "PAN123");

        when(proposalRepository.findById(1L)).thenReturn(Optional.of(p));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));

        assertThrows(BusinessValidationException.class, () -> proposalService.submitProposal(1L));
    }

    @Test
    void testSubmitProposal_WrongSumAssured_ThrowsException() {
        Proposal p = new Proposal(1L, 1L, 10, 50000, 6000, "Jane", "PENDING", null, "YEARLY");
        Customer c = new Customer(1L, "John", 30, "PAN123");

        when(proposalRepository.findById(1L)).thenReturn(Optional.of(p));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));

        assertThrows(BusinessValidationException.class, () -> proposalService.submitProposal(1L));
    }

    @Test
    void testSubmitProposal_InvalidFrequency_ThrowsException() {
        Proposal p = new Proposal(1L, 1L, 10, 200000, 6000, "Jane", "PENDING", null, "DAILY");
        Customer c = new Customer(1L, "John", 30, "PAN123");

        when(proposalRepository.findById(1L)).thenReturn(Optional.of(p));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));

        assertThrows(BusinessValidationException.class, () -> proposalService.submitProposal(1L));
    }

    @Test
    void testSubmitProposal_MissingNominee_ThrowsException() {
        Proposal p = new Proposal(1L, 1L, 10, 200000, 6000, "", "PENDING", null, "YEARLY");
        Customer c = new Customer(1L, "John", 30, "PAN123");

        when(proposalRepository.findById(1L)).thenReturn(Optional.of(p));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));

        assertThrows(BusinessValidationException.class, () -> proposalService.submitProposal(1L));
    }

    @Test
    void testSubmitProposal_HighPremiumMissingPAN_ThrowsException() {
        Proposal p = new Proposal(1L, 1L, 10, 200000, 60000, "Jane", "PENDING", null, "YEARLY");
        Customer c = new Customer(1L, "John", 30, null);

        when(proposalRepository.findById(1L)).thenReturn(Optional.of(p));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));

        assertThrows(BusinessValidationException.class, () -> proposalService.submitProposal(1L));
    }

    @Test
    void testSubmitProposal_NomineeSameAsCustomer_ThrowsException() {
        Proposal p = new Proposal(1L, 1L, 10, 200000, 6000, "John", "PENDING", null, "YEARLY");
        Customer c = new Customer(1L, "John", 30, "PAN123");

        when(proposalRepository.findById(1L)).thenReturn(Optional.of(p));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));

        assertThrows(BusinessValidationException.class, () -> proposalService.submitProposal(1L));
    }
}