package com.gutfriendly.GutFriendly.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gutfriendly.GutFriendly.model.UserDetails;

@Repository
public interface UserRepo extends JpaRepository<UserDetails, Integer> {

    UserDetails findByPhoneNo(String PhoneNo);
}
