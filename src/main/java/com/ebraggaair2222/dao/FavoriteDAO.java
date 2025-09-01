package com.ebraggaair2222.dao;

import java.util.List;

import com.ebraggaair2222.dao.GenericDAO;
import com.ebraggaair2222.domain.Favorite;





public interface FavoriteDAO extends GenericDAO<Favorite, Integer> {
  
	List<Favorite> findAll();
	






}


