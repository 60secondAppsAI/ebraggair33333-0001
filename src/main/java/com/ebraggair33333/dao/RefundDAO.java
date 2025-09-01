package com.ebraggair33333.dao;

import java.util.List;

import com.ebraggair33333.dao.GenericDAO;
import com.ebraggair33333.domain.Refund;





public interface RefundDAO extends GenericDAO<Refund, Integer> {
  
	List<Refund> findAll();
	






}


