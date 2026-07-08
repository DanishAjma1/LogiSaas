package com.logix.saas.company.logistics.repository;

import com.logix.saas.company.logistics.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
