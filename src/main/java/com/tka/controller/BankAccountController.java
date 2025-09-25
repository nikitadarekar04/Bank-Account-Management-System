package com.tka.controller;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;
import com.tka.service.BankAccountService;
import com.tka.utility.BankAccountUtility;

public class BankAccountController {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		boolean isContinue=true;
		
		BankAccountService service=new BankAccountService();
		BankAccountUtility utility=new BankAccountUtility();
		
		do {
			System.out.println("1. Create New Account");
			System.out.println("2. Show Account");
			System.out.println("3. Delete Record");
			System.out.println("4. Update Record");
			System.out.println("5. Display Specific Row");
			System.out.println("6. Display Ascending Order Record");
			System.out.println("7.Display Descending Order Record");
			System.out.println("8.Display First Record");
			System.out.println("9.Display Last Record");
			System.out.println("10.Display Specific Column");
			System.out.println("11.Display All Records");
			System.out.println("0. Exit");
			
			int Choice=sc.nextInt();
			switch(Choice)
			{
			case 0:
			{
				isContinue=false;
				break;
			}
			case 1:
			{
				BankAccount bankAccount = utility.takeAccountDetail();
				String msg = service.createAccount(bankAccount);
				System.out.println(msg);
				break;
			}
			case 2:
			{   
				SessionFactory sf=HibernateConfig.getSessionFactory();
				Session session = sf.openSession();
				BankAccount bankaccount=session.get(BankAccount.class,2);
				bankaccount.display();
				break;
			}
			case 3:
			{  
				 SessionFactory sf = HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 
				 Transaction tr = session.beginTransaction();
				 BankAccount bankaccount=session.get(BankAccount.class,3);
				 if(bankaccount!=null)
				 {
					 session.delete(bankaccount);
					 tr.commit();
					 System.out.println("Account Deleted Susscessfully........");

				 }
				 else
				 {
					 System.out.println("Account Not Deleted........");
				 }
				 tr.commit();
				break;
			}
			case 4:
			{
				 SessionFactory sf =  HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 Transaction tr = session.beginTransaction();
				 BankAccount account = session.get(BankAccount.class, 5);

				    if (account != null) {
				        account.setAccountNumber("10010");
				        account.setAccountHolderName("Asmita");
				        account.setBalance(10000);
				        account.setAccountType("Saving");
				        account.setCreateAt("11-2-2004");
				        account.setBranch("sakol");
				        account.setIfscCode("SBIN0003");

				       
				        tr.commit();
				        System.out.println("Account updated successfully!");
				    } else {
				        System.out.println("No account found with id=5");
				    }
				 tr.commit();
				break;
			}
			case 5:{
				
				SessionFactory sf =  HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 List<BankAccount> accounts = session.byMultipleIds(BankAccount.class).multiLoad(1,2,3,4);
				 for (BankAccount bankAccount : accounts) {
					if (bankAccount !=null) {
						bankAccount.display();
					}
				}
				 break;
			}
			case 6:{
				//user want to give asc data
				 SessionFactory sf = (SessionFactory) HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 Criteria criteria = session.createCriteria(BankAccount.class);
				 criteria.addOrder(Order.asc("accountHolderName"));
				 List<BankAccount> list = criteria.list();
				 for (BankAccount bankAccount : list) {
					 bankAccount.display();
				}
				 break;
			} 
			case 7:{
				//user want to give desc order data
				 SessionFactory sf = (SessionFactory) HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 Criteria criteria = session.createCriteria(BankAccount.class);
				 criteria.addOrder(Order.desc("accountHolderName"));
				 List<BankAccount> list = criteria.list();
				 for (BankAccount bankAccount : list) {
					 bankAccount.display();
				}
				 break;
			} 
			
			case 8:{
				//user want to get Last three record
				 SessionFactory sf = (SessionFactory) HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 Criteria criteria = session.createCriteria(BankAccount.class);
				 criteria.addOrder(Order.desc("id"));
				 criteria.setFirstResult(0);
				 criteria.setMaxResults(2);
				 List<BankAccount> list = criteria.list();
				 for (BankAccount bankAccount : list) {
					 bankAccount.display();
				}
				 break;
			} 
			case 9:{
				//user want to get first three record
				 SessionFactory sf = (SessionFactory) HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 Criteria criteria = session.createCriteria(BankAccount.class);
				 criteria.setFirstResult(1);
				 criteria.setMaxResults(3);
				 List<BankAccount> list = criteria.list();
				 for (BankAccount bankAccount : list) {
					 bankAccount.display();
				}
				 break;
			} 
			case 10:
			{
				 SessionFactory sf = (SessionFactory) HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 
				 Criteria criteria = session.createCriteria(BankAccount.class);
				 PropertyProjection holderName = Projections.property("accountHolderName");
				 PropertyProjection balance = Projections.property("balance");
				 
				 ProjectionList projectionList = Projections.projectionList();
				 projectionList.add(holderName);
				 projectionList.add(balance);
				 
				 criteria.setProjection(projectionList);
				 List<Object[]> list = criteria.list();
				 for (Object[] objects : list) {
					System.out.print(objects[0]+"\t");
					System.out.println(objects[1]);
				}
				 break;
			} 
			case 11:{
				 SessionFactory sf = (SessionFactory) HibernateConfig.getSessionFactory();
				 Session session = sf.openSession();
				 Criteria criteria = session.createCriteria(BankAccount.class);
				 List<BankAccount> list = criteria.list();
				 for (BankAccount bankAccount : list) {
					 bankAccount.display();
				}
			} 
			break;
			}

		}while(isContinue);
		
		System.out.println("Terminated..........");

	}

}
