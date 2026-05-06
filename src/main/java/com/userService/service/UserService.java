package com.userService.service;

import java.util.List;

import com.userService.entity.Products;
import com.userService.entity.User;

public interface UserService {

	User saveUserData(User user);
	List<User> getAllUsers();
	 List<Products> getAllProductsFromProductService();
}
