package com.userService.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.userService.client.ProductClient;
import com.userService.entity.Products;
import com.userService.entity.User;
import com.userService.repository.UserRepository;
import com.userService.service.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
    private ProductClient productClient;
	
	@Override
	public User saveUserData(User user) {
		User saveUser=userRepository.save(user);
		return saveUser;
	}

	@Override
	public List<User> getAllUsers() {
		List<User> getAllUsers=userRepository.findAll();
		return getAllUsers;
	}

	@Override
	public List<Products> getAllProductsFromProductService() {
		List<Products> getProduct=productClient.getProducts();
		return getProduct;
	}

}
