package com.tiny;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Delete {

	public static void main(String[] args) {
		
        EntityManagerFactory emf=Persistence.createEntityManagerFactory("vikas");
		
		EntityManager em=emf.createEntityManager();
		
		EntityTransaction et=em.getTransaction();
		
		
		Student s=em.find(Student.class, 7);
		
		et.begin();
		em.remove(s);
		et.commit();
		
		System.out.println("Deleted");
	}

}
