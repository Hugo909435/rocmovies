package com.ndroc.rocmovies.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ndroc.rocmovies.entity.Borrow;
import java.util.List;

@Repository
public interface BorrowRepository extends JpaRepository<Borrow, Integer> {
    List<Borrow> findByCustomerCustomerId(Integer customerId);
}
