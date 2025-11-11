package com.sana.sunil.UserService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.sana.sunil.UserRepo.UserRepoInterface;
import com.sana.sunil.entites.user;

@Component
@Service
public class UserServiceClass implements UserServiceInterface {

	@Autowired
	private UserRepoInterface ur;
	public UserRepoInterface getUr() {
		return ur;
	}

	public void setUr(UserRepoInterface ur) {
		this.ur = ur;
	}

	@Override
	public void insertUser(user u) {
		// TODO Auto-generated method stub
		ur.save(u);

	}

	
	@Override
	public void updateUser(user u) {
		// TODO Auto-generated method stub
		ur.save(u);

	}

	@Override
	public void deleteUser(user u) {
		// TODO Auto-generated method stub
		ur.delete(u);
	}

	@Override
	public user findbyid(int id) {
		// TODO Auto-generated method stub
		user u=ur.findById(id).get();
		return u;
	}

	@Override
	public List<user> findall() {
		// TODO Auto-generated method stub
		List<user> u=ur.findAll();
		return u;
	}

	@Override
	public user findByUsername(String username) {
		// TODO Auto-generated method stub
		user u=ur.findByUsername(username);
		return u;
	}

}
