package com.ebraggair33333.dao;

import java.util.List;

import com.ebraggair33333.dao.GenericDAO;
import com.ebraggair33333.domain.Message;





public interface MessageDAO extends GenericDAO<Message, Integer> {
  
	List<Message> findAll();
	






}


