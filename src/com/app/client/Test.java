package com.app.client;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.app.config.HibernateUtil;
import com.app.model.Department;
import com.app.model.Employee;

public class Test {

	Session session = HibernateUtil.getSessionFactory().openSession();

	public void create() {
		
		
		Department dev = new Department();

		dev.setDid(101);
		dev.setName("Developemnt");
	
		

		Department testing = new Department();

		testing.setDid(102);
		testing.setName("Testing");
		

		Department prod = new Department();

		prod.setDid(104);
		prod.setName("Devops");
		

		List<Department> list = new ArrayList<Department>();

		list.add(dev);
		list.add(testing);
		list.add(prod);
		
		Employee emp = new Employee();
		emp.setName("dnyana");
		emp.setDep(list);  //karan list mdhe aaple sare department store aahe mhanun list refrence variable pass kele

		dev.setEmp(emp);    // deaprtment madhe employee ahe mhmun departobject ni  emp set kela
		testing.setEmp(emp);
		prod.setEmp(emp);


		session.persist(emp);
		session.persist(prod);
		session.persist(testing);
		session.persist(dev);

		session.beginTransaction().commit(); //changes permently save karnyasathi 
		;

	}

	public void getData() {
		Employee e = session.get(Employee.class, 1);

		System.out.println(e.getEid());
		System.out.println(e.getName());

		List<Department> list = e.getDep();

		for (Department d : list) {
			System.out.println(d.getDid() + " " + d.getName());

		}

	}

	public static void main(String[] args) {
		Test test = new Test();
		//test.create();
		test.getData();

	}

}
