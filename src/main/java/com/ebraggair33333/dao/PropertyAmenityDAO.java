package com.ebraggair33333.dao;

import java.util.List;

import com.ebraggair33333.dao.GenericDAO;
import com.ebraggair33333.domain.PropertyAmenity;





public interface PropertyAmenityDAO extends GenericDAO<PropertyAmenity, Integer> {
  
	List<PropertyAmenity> findAll();
	






}


