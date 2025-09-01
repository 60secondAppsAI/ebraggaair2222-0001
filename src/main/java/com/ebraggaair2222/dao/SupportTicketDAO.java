package com.ebraggaair2222.dao;

import java.util.List;

import com.ebraggaair2222.dao.GenericDAO;
import com.ebraggaair2222.domain.SupportTicket;





public interface SupportTicketDAO extends GenericDAO<SupportTicket, Integer> {
  
	List<SupportTicket> findAll();
	






}


