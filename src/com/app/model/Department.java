package com.app.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Department {
	@Id
	private int did;
	private String name;
	@ManyToOne(cascade = CascadeType.ALL)
    private Employee emp;

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmp(Employee emp) {

		this.emp = emp;
	}

	public Employee getEmp() {
		return emp;
	}

}
