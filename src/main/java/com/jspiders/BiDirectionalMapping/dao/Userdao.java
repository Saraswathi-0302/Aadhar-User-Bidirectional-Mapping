package com.jspiders.BiDirectionalMapping.dao;

import com.jspiders.BiDirectionalMapping.dto.User;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Userdao 
{
	public static void insertUser(int userId, String userName, String email, long contact)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		System.out.println("JPA Step 1 Completed");
		EntityManager manager = factory.createEntityManager();
		System.out.println("JPA Step 2 Completed");
		EntityTransaction transaction = manager.getTransaction();
		System.out.println("JPA Step 3 Completed");

		User user = new User();
		user.setUserId(userId);
		user.setUserName(userName);
		user.setEmail(email);
		user.setContact(contact);


		transaction.begin();
		manager.persist(user);
		transaction.commit();
		System.out.println("Inserted successfully");
	}

	public static void findUser(int userId)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		System.out.println("JPA Step 1 Completed");
		EntityManager manager = factory.createEntityManager();
		System.out.println("JPA Step 2 Completed");

		User user = manager.find(User.class, userId);
		System.out.println(user.getUserId());
		System.out.println(user.getUserName());
		System.out.println(user.getEmail());
		System.out.println(user.getContact());	

	}
}
