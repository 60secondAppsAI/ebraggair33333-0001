package com.ebraggair33333.dao;

import java.util.List;

import com.ebraggair33333.dao.GenericDAO;
import com.ebraggair33333.domain.Property;





public interface PropertyDAO extends GenericDAO<Property, Integer> {
  
	List<Property> findAll();
	






}


