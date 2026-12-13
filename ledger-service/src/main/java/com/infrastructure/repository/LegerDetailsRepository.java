package com.infrastructure.repository;

import com.infrastructure.entities.LedgerDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LegerDetailsRepository  extends JpaRepository<LedgerDetail,Long > {
}
