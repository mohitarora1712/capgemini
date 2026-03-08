package com.lpu.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lpu.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

@Controller
public class MyController {

	EntityManagerFactory emf =
			Persistence.createEntityManagerFactory("dev");


	// REGISTER PAGE
	@RequestMapping("/register")
	public String registerPage(Model model) {

		model.addAttribute("employee",
				new Employee());

		return "register.jsp";
	}


	// SAVE NEW EMPLOYEE
	@RequestMapping("/save")
	public String saveEmployee(
			@ModelAttribute Employee employee) {

		EntityManager em =
				emf.createEntityManager();

		em.getTransaction().begin();

		em.persist(employee);

		em.getTransaction().commit();

		em.close();

		return "redirect:/findAll";
	}


	// DISPLAY ALL
	@RequestMapping("/findAll")
	public String findAllEmployee(Model model) {

		EntityManager em =
				emf.createEntityManager();

		Query query =
				em.createQuery(
						"select e from Employee e");

		List<Employee> list =
				query.getResultList();

		model.addAttribute("list", list);

		em.close();

		return "displayAll.jsp";
	}


	// OPEN UPDATE PAGE
	@RequestMapping("/updatePage")
	public String updatePage(
			@RequestParam("id") int id,
			Model model) {

		EntityManager em =
				emf.createEntityManager();

		Employee employee =
				em.find(Employee.class, id);

		model.addAttribute("employee",
				employee);

		em.close();

		return "update.jsp";
	}


	// UPDATE EMPLOYEE
	@RequestMapping("/update")
	public String updateEmployee(
			@ModelAttribute Employee employee) {

		EntityManager em =
				emf.createEntityManager();

		em.getTransaction().begin();

		em.merge(employee);

		em.getTransaction().commit();

		em.close();

		return "redirect:/findAll";
	}



	// DELETE EMPLOYEE
	@RequestMapping("/delete")
	public String deleteEmployee(
			@RequestParam("id") int id) {

		EntityManager em =
				emf.createEntityManager();

		em.getTransaction().begin();

		Employee employee =
				em.find(Employee.class, id);

		if(employee!=null) {

			em.remove(employee);
		}

		em.getTransaction().commit();

		em.close();

		return "redirect:/findAll";
	}

}