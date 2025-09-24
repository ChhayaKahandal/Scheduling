package com.example.demo.service;

import java.util.Date;
import java.util.List;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.demo.Dao.User;
import com.example.demo.model.Users;

@Service
public class UserService
{
	@Autowired
	 private User user;
      private static Logger logger=LoggerFactory.getLogger(UserService.class);
      
      
      @Scheduled(fixedRate=5000)//5 second
      public void saveUser()
      {
    	  Users users=new Users();
    	  users.setName("user"+new Random().nextInt());
    	  user.save(users);
    	  logger.info("Add service calling....."+new Date()+toString());
      }
      
      
      
      @Scheduled(cron="0/15 * * * * *")
      public void getAllUsers()
      {
    	  List<Users> findAll=user.findAll();
    	  logger.info("Datafrom" +findAll);
      }
}
