
package com.threadtrace.threadtrace;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductionRecordRepository
        extends JpaRepository<ProductionRecord, Long> {

    boolean existsByProductionCode(String productionCode);

    long countByStatusIgnoreCase(String status);
}
