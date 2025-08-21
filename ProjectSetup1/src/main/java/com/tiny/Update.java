package com.tiny;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Update {

	public static void main(String[] args) {
		
EntityManagerFactory emf=Persistence.createEntityManagerFactory("vikas");
		
		EntityManager em=emf.createEntityManager();
		
		EntityTransaction et=em.getTransaction();
		
		
		Student s = em.find(Student.class,3);
		
		et.begin();
		
		s.setAge(41);
		
		et.commit();
		
		System.out.println("data update");
          
		
	}

}

