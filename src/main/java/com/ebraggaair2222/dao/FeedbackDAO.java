package com.ebraggaair2222.dao;

import java.util.List;

import com.ebraggaair2222.dao.GenericDAO;
import com.ebraggaair2222.domain.Feedback;





public interface FeedbackDAO extends GenericDAO<Feedback, Integer> {
  
	List<Feedback> findAll();
	






}


