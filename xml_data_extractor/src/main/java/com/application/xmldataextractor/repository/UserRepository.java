package com.application.xmldataextractor.repository;

import com.application.xmldataextractor.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
