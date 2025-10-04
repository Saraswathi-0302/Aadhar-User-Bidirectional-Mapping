package com.jspiders.BiDirectionalMapping.dao;

import com.jspiders.BiDirectionalMapping.dto.Aadhar;
import com.jspiders.BiDirectionalMapping.dto.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Aadhardao 
{
	public static void insertAadhar(int adharid, long adharnumber, String name, String address,int userid)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		System.out.println("JPA Step 1 Completed");
		EntityManager manager = factory.createEntityManager();
		System.out.println("JPA Step 2 Completed");
		EntityTransaction transaction = manager.getTransaction();
		System.out.println("JPA Step 3 Completed");
		
		User user = manager.find(User.class, userid);
		
		Aadhar aadhar = new Aadhar();
		
		aadhar.setAdharid(adharid);
		aadhar.setAdharnumber(adharnumber);
		aadhar.setName(name);
		aadhar.setAddress(address);
		user.setAadhar(aadhar);
		
		transaction.begin();
		manager.persist(aadhar);
		transaction.commit();
		System.out.println("Inserted successfully");
	}
	
	public static void findAadhar(int adharid)
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		System.out.println("JPA Step 1 Completed");
		EntityManager manager = factory.createEntityManager();
		System.out.println("JPA Step 2 Completed");
		
		Aadhar aadhar = manager.find(Aadhar.class, adharid);
		System.out.println(aadhar.getAdharid());
		System.out.println(aadhar.getAdharnumber());
		System.out.println(aadhar.getName());
		System.out.println(aadhar.getAddress());	
	}
}
