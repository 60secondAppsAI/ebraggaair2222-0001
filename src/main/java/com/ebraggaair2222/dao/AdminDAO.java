package com.ebraggaair2222.dao;

import java.util.List;

import com.ebraggaair2222.dao.GenericDAO;
import com.ebraggaair2222.domain.Admin;





public interface AdminDAO extends GenericDAO<Admin, Integer> {
  
	List<Admin> findAll();
	






}


