package com.skill.main;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.skill3.entity.Product;
import com.skill3.util.HibernateUtil;

public class HQLDemo {

public static void main(String[] args){

Session s=HibernateUtil.getSessionFactory().openSession();

// ASC price
s.createQuery("FROM Product ORDER BY price",Product.class)
.list().forEach(System.out::println);

// DESC price
s.createQuery("FROM Product ORDER BY price DESC",Product.class)
.list().forEach(System.out::println);

// highest quantity
s.createQuery("FROM Product ORDER BY quantity DESC",Product.class)
.list().forEach(System.out::println);

// pagination first 3
Query<Product> q=s.createQuery("FROM Product",Product.class);
q.setFirstResult(0);
q.setMaxResults(3);
q.list().forEach(System.out::println);

// next 3
q.setFirstResult(3);
q.list().forEach(System.out::println);

// total count
Long total=s.createQuery("SELECT COUNT(*) FROM Product",Long.class)
.uniqueResult();
System.out.println("Total="+total);

// available count
Long avail=s.createQuery(
"SELECT COUNT(*) FROM Product WHERE quantity>0",Long.class)
.uniqueResult();
System.out.println("Available="+avail);

// group by description
List<Object[]> list=s.createQuery(
"SELECT description,COUNT(*) FROM Product GROUP BY description")
.list();
for(Object[] r:list)
System.out.println(r[0]+" "+r[1]);

// min max price
Object[] obj=(Object[])s.createQuery(
"SELECT MIN(price),MAX(price) FROM Product")
.uniqueResult();
System.out.println("Min="+obj[0]+" Max="+obj[1]);

// price range
s.createQuery("FROM Product WHERE price BETWEEN 1000 AND 5000",
Product.class).list().forEach(System.out::println);

// LIKE examples
s.createQuery("FROM Product WHERE name LIKE 'M%'",Product.class)
.list().forEach(System.out::println);

s.createQuery("FROM Product WHERE name LIKE '%e'",Product.class)
.list().forEach(System.out::println);

s.createQuery("FROM Product WHERE name LIKE '%at%'",Product.class)
.list().forEach(System.out::println);

s.createQuery("FROM Product WHERE LENGTH(name)=5",Product.class)
.list().forEach(System.out::println);

s.close();
}
}