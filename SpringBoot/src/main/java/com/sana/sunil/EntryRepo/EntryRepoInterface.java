package com.sana.sunil.EntryRepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sana.sunil.entites.data;


@Repository
public interface EntryRepoInterface extends JpaRepository<data,Integer> {

	public List<data> findByUserid(int userid);
}
