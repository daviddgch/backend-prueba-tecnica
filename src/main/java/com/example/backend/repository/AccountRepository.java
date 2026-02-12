package com.example.backend.repository;

import com.example.backend.model.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, Long> {

    @Query("SELECT new AccountEntity(a.id, a.customer, a.accountNumber, a.status) " +
            "FROM AccountEntity a " +
            "WHERE a.customer.id = :customerId")
    List<AccountEntity> findAllByCustomerIdCustom(@Param("customerId") Long customerId);

    @Query(value = "SELECT NEXT VALUE FOR account_num_seq", nativeQuery = true)
    Long getNextAccountNumber();

}