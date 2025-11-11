package com.sana.sunil.UserService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sana.sunil.entites.user;

@Service
public interface UserServiceInterface {

	public void insertUser(user u);
	public void updateUser(user u);
	public void deleteUser(user u);
	public user findbyid(int id);
	public List<user> findall();
	public user findByUsername(String username);
}
