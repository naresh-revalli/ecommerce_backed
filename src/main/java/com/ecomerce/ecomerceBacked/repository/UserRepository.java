package com.ecomerce.ecomerceBacked.repository;

import com.ecomerce.ecomerceBacked.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository  extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
