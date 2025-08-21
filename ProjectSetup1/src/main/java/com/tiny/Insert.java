package com.tiny;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;


public class Insert {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("vikas");
		
		EntityManager em=emf.createEntityManager();
		
		EntityTransaction et=em.getTransaction();
		
		
		Student s=new Student();
		
		s.setId(7);
		s.setName("inba");
		s.setAge(19);
		
		et.begin();
		em.persist(s);
		et.commit();
		
		System.out.println("Data is inserted");
		
		
 
	}

}
