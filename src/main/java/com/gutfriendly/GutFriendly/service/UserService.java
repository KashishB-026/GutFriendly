package com.gutfriendly.GutFriendly.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gutfriendly.GutFriendly.dto.UserLoginDTO;
import com.gutfriendly.GutFriendly.model.UserDetails;
import com.gutfriendly.GutFriendly.repository.UserRepo;

@Service
public class UserService {

	@Autowired
	UserRepo repo;
	
	public void saveUser(UserDetails user) {
		repo.save(user);
	}

	public UserDetails login(UserLoginDTO loginDTO) {

	    System.out.println("Phone = " + loginDTO.getPhoneNo());
	    System.out.println("Password = " + loginDTO.getPassword());

	    UserDetails user = repo.findByPhoneNo(loginDTO.getPhoneNo());

	    System.out.println("User found = " + user);

	    if (user != null) {
	        System.out.println("DB Password = " + user.getPassword());
	    }

	    if (user != null &&
	        user.getPassword().equals(loginDTO.getPassword())) {
	        return user;
	    }

	    return null;
	}
	

}
