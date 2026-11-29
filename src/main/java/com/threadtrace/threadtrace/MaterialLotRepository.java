
package com.threadtrace.threadtrace;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaterialLotRepository
        extends JpaRepository<MaterialLot, Long> {

    boolean existsByLotCode(String lotCode);
}
