package com.ebraggair33333.dao;

import java.util.List;

import com.ebraggair33333.dao.GenericDAO;
import com.ebraggair33333.domain.Booking;





public interface BookingDAO extends GenericDAO<Booking, Integer> {
  
	List<Booking> findAll();
	






}


