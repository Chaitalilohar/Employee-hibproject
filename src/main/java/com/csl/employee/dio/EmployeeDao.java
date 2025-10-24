package com.csl.employee.dio;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.csl.employee.entity.Employee;

public class EmployeeDao {


	public static SessionFactory factory = null;
	Session session = null;
	
	public SessionFactory getFactory() {
		return factory = new Configuration().addAnnotatedClass(Employee.class).configure().buildSessionFactory();
			
	}
	
	public String saveEmployee(Employee emp) {
		session = getFactory().openSession();
		session.save(emp);
		session.beginTransaction().commit();
		return "Employee Added";
	}
	
	public String updateEmployee(Employee emp) {
		session = getFactory().openSession();
		session.update(emp);
		session.beginTransaction().commit();
		return "Employee Updated";
	}
	
	public String deleteEmployee(Employee emp) {
		session = getFactory().openSession();
		session.delete(emp);
		session.beginTransaction().commit();
		return "Employee Deleted";
	}
	
	public List<Employee> viewEmployee() {
		session = getFactory().openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		List<Employee> lemp = criteria.list();
		return lemp;
		
	}
}
