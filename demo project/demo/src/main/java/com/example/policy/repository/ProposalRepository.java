package com.example.policy.repository;


import com.example.policy.model.Proposal;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@Repository
public class ProposalRepository {
    private final ConcurrentHashMap<Long, Proposal> proposalMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Proposal save(Proposal proposal) {
        if (proposal.getId() == null) {
            proposal.setId(idGenerator.getAndIncrement());
        }
        proposalMap.put(proposal.getId(), proposal);
        return proposal;
    }

    public Optional<Proposal> findById(Long id) {
        return Optional.ofNullable(proposalMap.get(id));
    }

    public List<Proposal> findAll() {
        return new ArrayList<>(proposalMap.values());
    }

}
