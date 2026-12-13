package banking.service;
import banking.model.*;
import banking.persistence.*;
import java.sql.SQLException;
import java.util.*;
public class BankService {
 private final BankRepository repository;
 public BankService(){
     this(new MySqlBankRepository());
 }
 public BankService(BankRepository repository){
     this.repository=repository;
 }
 public boolean registerAccount(Account a){
     if(a==null)
         return false;
     try{repository.insertAccount(a);
         return true;
     }
     catch(SQLException e){
         System.err.println("Registration failed: "+e.getMessage());
         return false;
     }
 }
 public Account findAccount(String n){
     if(n==null||n.isBlank())return null;
     try{
         return repository.findAccount(n).orElse(null);
     }
     catch(SQLException e){
         System.err.println("Lookup failed: "+e.getMessage());
         return null;}}
 public boolean deposit(String n,double amount){
     if(!Double.isFinite(amount)||amount<=0)
         return false;
     Account a=findAccount(n);
     if(a==null)
         return false;
     try{
         a.deposit(amount);
         repository.persistOperation(a,last(a));
         return true;
     }
     catch(IllegalArgumentException|SQLException e){
         System.err.println("Deposit failed: "+e.getMessage());
         return false;
     }
 }
 public boolean withdraw(String n,double amount){
     if(!Double.isFinite(amount)||amount<=0)
         return false;
     Account a=findAccount(n);
     if(a==null||!a.withdraw(amount))
         return false;
     try{
         repository.persistOperation(a,last(a));
         return true;
     }
     catch(SQLException e){
         System.err.println("Withdrawal save failed: "+e.getMessage());
         return false;}
 }
 public double calculateInterest(String n){
     Account a=findAccount(n);return a==null?-1:a.calculateInterest();}
 public boolean creditInterest(String n){
     Account a=findAccount(n);
     if(a==null)
         return false;
     double interest=a.calculateInterest();
     if(!Double.isFinite(interest)||interest<=0)
         return false;
     try{a.deposit(interest);Transaction tx=new Transaction(TransactionType.INTEREST_CREDIT,interest,"Interest credited");
         repository.persistOperation(a,tx);
         return true;
     }catch(IllegalArgumentException|SQLException e){System.err.println("Interest credit failed: "+e.getMessage());return false;}}
 public void displayAccount(String n){
     Account a=findAccount(n);
     if(a==null)System.out.println("Account not found.");
     else a.displayAccountInfo();
 }
 public void displayAllAccounts(){
     try{List<Account> all=repository.findAllAccounts();
         if(all.isEmpty())System.out.println("No accounts registered.");
         else all.forEach(Account::displayAccountInfo);}
         catch(SQLException e){System.err.println("Could not list accounts: "+e.getMessage());}}
 public void displayTransactionHistory(String n){
     Account a=findAccount(n);
     if(a==null){
         System.out.println("Account not found.");
         return;}
     if(a.getTransactionHistory().isEmpty())System.out.println("No transactions recorded.");
     else a.getTransactionHistory().forEach(System.out::println);}
 private Transaction last(Account a){List<Transaction> h=a.getTransactionHistory();
     return h.get(h.size()-1);
 }
}
