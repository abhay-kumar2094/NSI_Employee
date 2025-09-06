package com.nit.NSI_Employee;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NSI_Employee_Service {
	@Autowired
	NSI_Employee_Dao dao;
	
	public List<NSI_Employee> all_NSI_Employee() {
		List<NSI_Employee> list=dao.all_NSI_Employee();
		return list;
	}
	
	public HashMap<String,String> name_domain() {
		List<NSI_Employee> list=dao.all_NSI_Employee();
		HashMap<String,String> Name_Domain=new HashMap<String,String>();
		
		for(NSI_Employee emp: list) {
			if(emp.Name.equals("Sunil")) {
				String name=emp.getName();
				String domain=emp.getDomain_Name();
				Name_Domain.put(name, domain);
			}
		}
		return Name_Domain;
	}

	public void Shailendra_Record(NSI_Employee emp) {
		dao.Shailendra_Record(emp);
		
	}

	public void Jagdish_Record(NSI_Employee emp) {
		dao.Jagdish_Record(emp);
		
	}

	public void Jagdish_Update(NSI_Employee emp) {
		dao.Jagdish_Update(emp);
		
	}

	public void delete(Long id) {
		dao.delete(id);
		
	}

	public HashMap<Long,String> Id_Name(Long id, String name) {
		dao.Id_Name(id,name);
		return dao.Id_Name(id, name);
		
	}

	public int delete(String name) {
		dao.delete(name);
		return dao.delete(name);
	}

	public void Sunil_Update(String name) {
		List<NSI_Employee> list=dao.all_NSI_Employee();
		for(NSI_Employee emp:list) {
			if(emp.getDomain_Name().equals(name)) {
			emp.setExperience(13);
			}
			dao.Sunil_Update(emp);
		}
	}
}
