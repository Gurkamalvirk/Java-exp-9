package com.example;
import jakarta.persistence.*;
@Entity
public class Account{
 @Id
 private int id;
 private String name;
 private double balance;
 public Account(){}
 public Account(int i,String n,double b){id=i;name=n;balance=b;}
 public int getId(){return id;}
 public String getName(){return name;}
 public double getBalance(){return balance;}
 public void setBalance(double b){balance=b;}
}