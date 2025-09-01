package com.ebraggaair2222.dao;

import java.util.List;

import com.ebraggaair2222.dao.GenericDAO;
import com.ebraggaair2222.domain.TicketResponse;





public interface TicketResponseDAO extends GenericDAO<TicketResponse, Integer> {
  
	List<TicketResponse> findAll();
	






}


