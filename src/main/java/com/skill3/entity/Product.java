package com.skill3.entity;

import javax.persistence.*;

@Entity
@Table(name="products")
public class Product {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private int id;

private String name;
private String description;
private double price;
private int quantity;

public Product(){}

public Product(String n,String d,double p,int q){
name=n;
description=d;
price=p;
quantity=q;
}

public int getId(){ return id; }
public void setPrice(double price){ this.price=price; }
public void setQuantity(int q){ this.quantity=q; }

public String toString(){
return id+" "+name+" "+price+" "+quantity+" "+description;
}
}