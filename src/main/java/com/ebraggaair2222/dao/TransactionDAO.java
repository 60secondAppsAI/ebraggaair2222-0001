package com.ebraggaair2222.dao;

import java.util.List;

import com.ebraggaair2222.dao.GenericDAO;
import com.ebraggaair2222.domain.Transaction;





public interface TransactionDAO extends GenericDAO<Transaction, Integer> {
  
	List<Transaction> findAll();
	






}


