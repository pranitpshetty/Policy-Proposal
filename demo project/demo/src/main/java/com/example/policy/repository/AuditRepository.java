package com.example.policy.repository;

import com.example.policy.model.AuditRecord;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;


@Repository
public class AuditRepository {
    private final ConcurrentHashMap<Long, AuditRecord> auditMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public AuditRecord save(AuditRecord record) {
        if (record.getId() == null) {
            record.setId(idGenerator.getAndIncrement());
        }
        auditMap.put(record.getId(), record);
        return record;
    }


    public List<AuditRecord> findByProposalId(Long proposalId) {
        return auditMap.values().stream()
                .filter(record -> proposalId.equals(record.getProposalId()))
                .toList();
    }

    public List<AuditRecord> findAll() {
        return new ArrayList<>(auditMap.values());
    }

}
