package com.userService.dto;

import java.util.List;

import com.userService.entity.Products;
import com.userService.entity.User;

import lombok.Data;

@Data
public class UserDTO {

	private User user;
	
	private List<Products> products;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<Products> getProducts() {
		return products;
	}

	public void setProducts(List<Products> products) {
		this.products = products;
	}
	
	
}
