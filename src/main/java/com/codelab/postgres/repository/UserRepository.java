package com.codelab.postgres.repository;

import com.codelab.postgres.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {

}


