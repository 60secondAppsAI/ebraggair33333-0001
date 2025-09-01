package com.ebraggair33333.dao;

import java.util.List;

import com.ebraggair33333.dao.GenericDAO;
import com.ebraggair33333.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


