package com.sana.sunil.EntryService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.sana.sunil.EntryRepo.EntryRepoInterface;
import com.sana.sunil.entites.data;

@Service
@Component
public class EntryService implements EntryInterface {

	@Autowired
	private EntryRepoInterface er;
	public EntryRepoInterface getEr() {
		return er;
	}

	public void setEr(EntryRepoInterface er) {
		this.er = er;
	}

	@Override
	public void insertdata(data d) {
		// TODO Auto-generated method stub
    er.save(d);
	}

	@Override
	public void updatedata(data d) {
		// TODO Auto-generated method stub
		er.save(d);

	}

	@Override
	public void deletedata(data d) {
		// TODO Auto-generated method stub
		er.delete(d);

	}

	@Override
	public data findbyid(int id) {
		// TODO Auto-generated method stub
		data d=er.findById(id).get();
		return d;
	}

	@Override
	public List<data> findall() {
		// TODO Auto-generated method stub
		List<data> d=er.findAll();
		return d;
	}

	@Override
	public List<data> findByUserid(int id) {
		// TODO Auto-generated method stub
		List<data> d=er.findByUserid(id);
		return d;
	}

}
