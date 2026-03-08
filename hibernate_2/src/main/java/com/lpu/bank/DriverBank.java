package com.lpu.bank;

import java.util.Arrays;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DriverBank implements BankAccountCrud{
	EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
	EntityManager em= emf.createEntityManager();
	EntityTransaction et= em.getTransaction();	
	public static void main(String[] args) {
		
		
		Bank bank=new Bank();
		bank.setId(5);
		bank.setName("SBI");
		
		
		Account a=new Account();
		a.setAccountId(304);
		a.setName("Abhinav");
		a.setBankId(bank);
		
		Account a2=new Account();
		a2.setAccountId(305);
		a2.setName("Abhinav");
		a2.setBankId(bank);
		
		Account a3=new Account();
		a3.setAccountId(306);
		a3.setName("Abhinav");
		a3.setBankId(bank);
		
		List<Account> acc=Arrays.asList(a,a2,a3);
		
		DriverBank d=new DriverBank();
		d.saveBank(bank);
		d.updateBank(5);
		d.findBankByID(5);
		d.findBankByName("SBI");
		d.assignAccountsToBank(5, acc);
		d.findAllAccountsInBank(5);
	}

	@Override
	public void saveBank(Bank bank) {
		// TODO Auto-generated method stub
		
		et.begin();
		em.persist(bank);
		et.commit();
		System.out.println("Saved");
		
	}

	@Override
	public void updateBank(int id) {
		// TODO Auto-generated method stub
		Bank b=em.find(Bank.class, id);
		b.setName("HDFC");
		et.begin();
		em.merge(b);
		et.commit();
		
	}

	@Override
	public Bank findBankByID(int id) {
		// TODO Auto-generated method stub
		Bank a=em.find(Bank.class, id);
		System.out.println("Find By Id");
		return a;
	}

	@Override
	public Bank findBankByName(String name) {
		// TODO Auto-generated method stub
		Bank b=em.find(Bank.class, name);
		System.out.println("Find By Name");
		return b;
	}

//	@Override
//	public void assignAccountToBank(int bankId, Account newAccount) {
//		// TODO Auto-generated method stub
//		Bank c=em.find(Bank.class, bankId);
//		c.setAccountId(newAccount);
//		
//	}
	

	@Override
	public void assignAccountsToBank(int bankId, List<Account> accounts) {
		// TODO Auto-generated method stub
		Bank c=em.find(Bank.class, bankId);
		c.setAccountId(accounts);
		System.out.println("Assigned Accounts");
		
	}

	@Override
	public List<Account> findAllAccountsInBank(int bankId) {
		// TODO Auto-generated method stub
		Bank  l=em.find(Bank.class, bankId);
		System.out.println("Find All");
		return l.getAccountId();
		
	}

}
