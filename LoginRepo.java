package com.card.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.card.entity.User;

@Repository
public interface LoginRepo extends JpaRepository<User, String> {

}
