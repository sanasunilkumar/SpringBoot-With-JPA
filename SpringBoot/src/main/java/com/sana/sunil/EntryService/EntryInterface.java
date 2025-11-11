package com.sana.sunil.EntryService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sana.sunil.entites.data;
import com.sana.sunil.entites.user;

@Service
public interface EntryInterface {

	
	public void insertdata(data d);
	public void updatedata(data d);
	public void deletedata(data d);
	public data findbyid(int id);
	public List<data> findall();
	public List<data> findByUserid(int id);
}
