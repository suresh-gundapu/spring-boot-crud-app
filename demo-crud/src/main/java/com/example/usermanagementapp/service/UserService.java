package com.example.usermanagementapp.service;
import com.example.usermanagementapp.entity.User;
import java.util.List;
import com.example.usermanagementapp.dto.UserDto; // దీన్ని ఇంపోర్ట్ చెయ్యి


public interface UserService {

	 	List<User> getAllUsers();

	    User saveUser(User user);

	    User getUserById(Long id);

	    void deleteUserById(Long id);
	    
	    void saveUser(UserDto userDto); // రిజిస్ట్రేషన్ కోసం ఈ కొత్త మెథడ్
	    User findByEmail(String email); // ఈ మెథడ్ యాడ్ చెయ్యి

}
