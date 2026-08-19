package com.app.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

// employee deoartement

@Entity
public class Employee {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int eid;
private String name;
	

@OneToMany(cascade = CascadeType.ALL)
private List<Department>dep;


public int getEid() {
	return eid;
}


public void setEid(int eid) {
	this.eid = eid;
}


public String getName() {
	return name;
}


public void setName(String name) {
	this.name = name;
}


public List<Department> getDep() {
	return dep;
}


public void setDep(List<Department> dep) {
	this.dep = dep;
}

}
