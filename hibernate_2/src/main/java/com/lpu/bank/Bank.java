package com.lpu.bank;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Bank {
	@Id
	private int bankId;
	private String bankname;
	
	@OneToMany(mappedBy = "bankId" ,cascade=CascadeType.PERSIST)
	private List<Account> accountId;
	public List<Account> getAccountId() {
		return accountId;
	}
	public void setAccountId(List<Account> accountId) {
		this.accountId = accountId;
	}
	public int getId() {
		return bankId;
	}
	public void setId(int id) {
		this.bankId = id;
	}
	public String getName() {
		return bankname;
	}
	public void setName(String bankname) {
		this.bankname = bankname;
	}
	
	public Bank() {
		// TODO Auto-generated constructor stub
	}
	
	
}
