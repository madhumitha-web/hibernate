package com.tiny;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Read {

	public static void main(String[] args) {
	
EntityManagerFactory emf=Persistence.createEntityManagerFactory("vikas");
		
		EntityManager em=emf.createEntityManager();
		
		EntityTransaction et=em.getTransaction();

		
	Student s=em.find(Student.class,1);
	Student d=em.find(Student.class,2);
	Student e=em.find(Student.class,3);
	
	System.out.println("rollNo:"+s.getId());
	System.out.println("name:"+ s.getName());
	System.out.println("name:"+ s.getAge());

	
	
	}

}
