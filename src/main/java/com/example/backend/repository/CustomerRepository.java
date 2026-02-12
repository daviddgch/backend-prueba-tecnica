package com.example.backend.repository;
import com.example.backend.model.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    @Query("SELECT new CustomerEntity(c.id, c.documentType, c.documentNumber, c.fullName, c.email) " +
            "FROM CustomerEntity c ")
    List<CustomerEntity> findAll();

    boolean existsByDocumentNumber(String documentNumber);
}