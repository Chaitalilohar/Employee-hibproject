package com.csl.employee.controller;

import com.csl.employee.dio.EmployeeDao;
import com.csl.employee.entity.Employee;

public class EmployeeController {

	public static void main(String[] args) {
		
		EmployeeDao dao = new EmployeeDao();
		
		Employee employee = new Employee("Chaitali", 65000);
		System.out.println(dao.saveEmployee(employee));
		
		
		
	}
}
