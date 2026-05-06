package com.userService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import com.userService.entity.Products;
import com.userService.entity.User;
import com.userService.serviceImpl.UserServiceImpl;

@RestController
@RequestMapping("/user-service")
public class UserController {

	@Autowired
	private UserServiceImpl userServiceImpl;

    
	@PostMapping
	public ResponseEntity<User> saveUser(@RequestBody User user)
	{
		User saveUser=userServiceImpl.saveUserData(user);
		return new ResponseEntity<User>(saveUser,HttpStatus.CREATED);
		
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getAllUsers()
	{
		List<User> getAllUsers=userServiceImpl.getAllUsers();
		return new ResponseEntity<List<User>>(getAllUsers,HttpStatus.CREATED);
	}
	
	@GetMapping("/getProducts")
	public ResponseEntity<List<Products>> getProducts()
	{
		List<Products> getProducts=userServiceImpl.getAllProductsFromProductService();
		return new ResponseEntity<List<Products>>(getProducts,HttpStatus.OK);
	}
	
}
