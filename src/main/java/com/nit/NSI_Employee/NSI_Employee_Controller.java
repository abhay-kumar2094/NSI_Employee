package com.nit.NSI_Employee;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("api/NSI_Employee")
@RestController
public class NSI_Employee_Controller {
	@Autowired
	NSI_Employee_Service service;
	
	@GetMapping("All_Employee")
	public List<NSI_Employee> all_NSI_Employee() {
		List<NSI_Employee> list=service.all_NSI_Employee();
		return list;
		}
	@GetMapping("Sunil_Details")
	public HashMap<String,String> name_domain() {
		HashMap<String,String> Name_Domain=service.name_domain();
		return Name_Domain;
	}
	@PostMapping("Shailendra_Record")
	public void Shailendra_Record(@RequestBody NSI_Employee emp) {
		System.out.println("Shailendra Record:--"+emp);
		service.Shailendra_Record(emp);
	}
	@PostMapping("Jagdish_Record")
	public void jagdish_record(@RequestBody NSI_Employee emp) {
		System.out.println("Jagdish Record:--"+emp);
		service.Shailendra_Record(emp);
	}
	@PostMapping("Sunil_Record")
	public void Jagdish_Record(@RequestBody NSI_Employee emp) {
		System.out.println("Jagdish_Record:--"+emp);
		service.Jagdish_Record(emp);
	}
	@PutMapping("Jagdish_Update")
	public void Jagdish_Update(@RequestBody NSI_Employee emp) {
		System.out.println("Jagdish_Update:--"+emp);
		service.Jagdish_Update(emp);
	}
	
	@PutMapping("Sunil_Update")
	public void Sunil_Update(@PathVariable String name) {
		System.out.println("Name:--"+name);
		service.Sunil_Update(name);
	}
	@DeleteMapping("Delete/{id}")
	public void delete(@PathVariable Long id) {
		System.out.println("ID:--"+id);
		service.delete(id);
	}
	@GetMapping("Id_Name/{id}/{name}")
		public HashMap<Long,String> Id_Name(@PathVariable Long id, @PathVariable String name) {
			service.Id_Name(id,name);
			return service.Id_Name(id, name);
		}
	@DeleteMapping("Abhay_Record/{name}")
	public int delete(@PathVariable String name) {
		System.out.println("Name:--"+name);
		service.delete(name);
		return service.delete(name);
	}
	}

