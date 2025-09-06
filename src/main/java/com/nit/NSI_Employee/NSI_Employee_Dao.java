package com.nit.NSI_Employee;

import java.util.HashMap;
import java.util.List;

import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class NSI_Employee_Dao {
	@Autowired
	SessionFactory factory;
	public List<NSI_Employee> all_NSI_Employee() {
		Session session=factory.openSession();
		Criteria criteria=session.createCriteria(NSI_Employee.class);
		List<NSI_Employee> list=criteria.list();
		return list;
		

	}
	public void Shailendra_Record(NSI_Employee emp) {
		Session session=factory.openSession();
		Transaction tx=session.beginTransaction();
		session.save(emp);
		tx.commit();
	}
	public void Jagdish_Record(NSI_Employee emp) {
		Session session=factory.openSession();
		Transaction tx=session.beginTransaction();
		session.save(emp);
		tx.commit();
	}
	public void Jagdish_Update(NSI_Employee emp) {
		Session session=factory.openSession();
		Transaction tx=session.beginTransaction();
		session.update(emp);
		tx.commit();
	}
	public void delete(Long id) {
		Session session=factory.openSession();
		Transaction tx=session.beginTransaction();
		Query query=session.createSQLQuery("delete from nsi_employee where id=:id");
		query.setParameter("id",id );
		int count=query.executeUpdate();
		System.out.println("Id= "+id);
		tx.commit();
		
	}
	public HashMap<Long,String> Id_Name(Long id, String name) {
		Session session=factory.openSession();
		Transaction tx=session.beginTransaction();
		Criteria criteria=session.createCriteria(NSI_Employee.class);
		List<NSI_Employee> list=criteria.list();
		HashMap<Long,String> id_name=new HashMap();
		for(NSI_Employee emp: list) {
			if(emp.Name.equals(name)&& emp.Id==id) {
				String emp_name=emp.getName();
				Long emp_id=emp.getId();
				id_name.put(id, name);
			}
		}
		
		return id_name;
		
	}
	public int delete(String name) {
		Session session=factory.openSession();
		Transaction tx=session.beginTransaction();
		Query query=session.createSQLQuery("delete from nsi_employee where name=:name");
		query.setParameter("name", name);
		int count=query.executeUpdate();
		System.out.println(count);
		tx.commit();
		return count;
	}
	public void Sunil_Update(NSI_Employee emp) {
		Session session=factory.openSession();
		Transaction tx=session.beginTransaction();
		if(emp!=null) {
		session.saveOrUpdate(emp);	
		}
		tx.commit();
	}

}
