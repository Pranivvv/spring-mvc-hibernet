package com.praniv.spring_mvc_hibernet.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.praniv.spring_mvc_hibernet.model.User;

@Component
public class UserDao {
	
	@Autowired
	SessionFactory sessionFactory; 
	
//	@Transactional
//	public List<User> getAll(){
//		Session session = sessionFactory.getCurrentSession();
//		List<User> users = session.createQuery("from User", User.class).list();
//		System.out.println(users);
//		return users;
//	}
	public List<User> getAll(){
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();
		List<User> users = session.createQuery("from User", User.class).list();
		tx.commit();
		return users;
	}
	
	@Transactional
	public User getUser(int id) {
		Session session = sessionFactory.getCurrentSession();
		return session.find(User.class, id);
	}
	
	@Transactional
	public void adduser(User user) {
		Session session = sessionFactory.getCurrentSession();
		session.save(user);
	}
}
