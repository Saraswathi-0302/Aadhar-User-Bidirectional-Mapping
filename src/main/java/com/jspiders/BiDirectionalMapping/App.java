package com.jspiders.BiDirectionalMapping;

import com.jspiders.BiDirectionalMapping.dao.Aadhardao;
import com.jspiders.BiDirectionalMapping.dao.Userdao;

//import jakarta.persistence.Persistence;

/**
 * Hello world!
 *
 */
 
public class App 
{
    public static void main( String[] args )
    {
        //System.out.println( "Hello World!" );
    	//Persistence.createEntityManagerFactory("development");
    	//Userdao.insertUser(1, "Saraswathi", "Saraswathi23@gmail.com", 8675890745l);
    	//Userdao.insertUser(2, "Sarah", "Sarah23@gmail.com", 6345678909l);
    	Aadhardao.insertAadhar(101, 333344447896l, "Saraswathi M", "Chennai", 1);
    }
}
