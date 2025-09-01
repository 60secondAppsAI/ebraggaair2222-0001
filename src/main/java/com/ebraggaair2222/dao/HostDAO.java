package com.ebraggaair2222.dao;

import java.util.List;

import com.ebraggaair2222.dao.GenericDAO;
import com.ebraggaair2222.domain.Host;





public interface HostDAO extends GenericDAO<Host, Integer> {
  
	List<Host> findAll();
	






}


