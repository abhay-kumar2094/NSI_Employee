package com.nit.NSI_Employee;

import javax.persistence.Entity;
import javax.persistence.Id;
@Entity
public class NSI_Employee {
	@Id
	public Long Id;
	public String Name;
	public String Domain_Name;
	public int Experience;
	
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getDomain_Name() {
		return Domain_Name;
	}
	public void setDomain_Name(String domain_Name) {
		Domain_Name = domain_Name;
	}
	public int getExperience() {
		return Experience;
	}
	public void setExperience(int experience) {
		Experience = experience;
	}
	public NSI_Employee(Long id, String name, String domain_Name, int experience) {
		super();
		Id = id;
		Name = name;
		Domain_Name = domain_Name;
		Experience = experience;
	}
	public NSI_Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "NSI_Employee [Id=" + Id + ", Name=" + Name + ", Domain_Name=" + Domain_Name + ", Experience="
				+ Experience + "]";
	}
	
	
}
