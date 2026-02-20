package com.skill.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.skill3.entity.Product;
import com.skill3.util.HibernateUtil;

public class InsertData {

public static void main(String[] args){

Session s=HibernateUtil.getSessionFactory().openSession();
Transaction tx=s.beginTransaction();

s.save(new Product("Mouse","Electronics",500,15));
s.save(new Product("Keyboard","Electronics",1200,8));
s.save(new Product("TV","Electronics",45000,3));
s.save(new Product("Bottle","Utility",200,25));
s.save(new Product("Bag","Accessories",1500,12));
s.save(new Product("Fan","Appliance",3000,7));
s.save(new Product("Watch","Accessories",2500,5));

tx.commit();
s.close();

System.out.println("Inserted");
}
}