package com.tka.service;

import com.tka.dao.BankAccountDao;
import com.tka.entity.BankAccount;

public class BankAccountService {
	
	public String createAccount(BankAccount account) {
		BankAccountDao  dao=new BankAccountDao();
	   String msg = dao.createAccount(account);
			
			return msg;
			
		}
		
	}

