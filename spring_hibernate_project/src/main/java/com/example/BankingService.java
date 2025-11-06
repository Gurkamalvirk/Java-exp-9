package com.example;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
@Service
public class BankingService{
 @Autowired
 private AccountRepository repo;
 @Transactional
 public void transferMoney(int from,int to,double amount){
     Account a1=repo.findById(from).get();
     Account a2=repo.findById(to).get();
     if(a1.getBalance()<amount) throw new RuntimeException("Insufficient balance!");
     a1.setBalance(a1.getBalance()-amount);
     a2.setBalance(a2.getBalance()+amount);
     repo.save(a1); repo.save(a2);
 }
}