package org.example.msaccount_se181559.repository;

import org.example.msaccount_se181559.model.SystemAccounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface AccountRepository extends JpaRepository<SystemAccounts, Integer> {
    Optional<SystemAccounts> findByEmail(String email);
}
