package com.lpu;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name = "book_table")
@Entity
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="book_name", unique = true, nullable = false)
	private String name;
	
	@Column(updatable = false)
	private String author;
	
	@CreationTimestamp
	private LocalDateTime ldt;
	
	@UpdateTimestamp
	private LocalDateTime ldt2;
	
	public Book() {
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public LocalDateTime getLdt() {
		return ldt;
	}

	public void setLdt(LocalDateTime ldt) {
		this.ldt = ldt;
	}

	public LocalDateTime getLdt2() {
		return ldt2;
	}

	public void setLdt2(LocalDateTime ldt2) {
		this.ldt2 = ldt2;
	}
	
	
	
	
}
