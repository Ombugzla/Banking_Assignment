package banking.model;
import java.util.*;

public abstract class Account {
 private final String accountNumber,accountHolder;
 protected double balance;
 private final List<Transaction> transactionHistory=new ArrayList<>();
 public Account(String number,String holder,double openingBalance){
     if(number==null||number.isBlank()||holder==null||holder.isBlank()||!Double.isFinite(openingBalance)||openingBalance<0)
         throw new IllegalArgumentException("Invalid account details or opening balance");
     accountNumber=number.trim();
     accountHolder=holder.trim();
     balance=openingBalance;}
 public String getAccountNumber(){
     return accountNumber;
 } 
 public String getAccountHolder(){
     return accountHolder;
 }
 public double getBalance(){
     return balance;
 }
 // The concurrent-work guide specifies void deposit(double), so keep this exact signature.
 public void deposit(double amount){
     validatePositiveAmount(amount);
     balance+=amount;
     recordTransaction(TransactionType.DEPOSIT,amount,"Cash deposit");
 }
 public abstract boolean withdraw(double amount);
 public abstract double calculateInterest();
 protected void recordTransaction(TransactionType type,double amount,String description){
     transactionHistory.add(new Transaction(type,amount,description));
 }
 public List<Transaction> getTransactionHistory(){
     return Collections.unmodifiableList(transactionHistory);
 } 
 public void restoreTransaction(Transaction tx){
     if(tx!=null)transactionHistory.add(tx);}
 protected static void validatePositiveAmount(double amount){
     if(!Double.isFinite(amount)||amount<=0)
         throw new IllegalArgumentException("Amount must be positive");}
 public void displayAccountInfo(){
     System.out.println("------------------------------");
     System.out.println("Account type: "+getClass().getSimpleName());
     System.out.println("Account number: "+accountNumber);
     System.out.println("Account holder: "+accountHolder);
     System.out.printf("Balance: KSh %.2f%n",balance);
     System.out.println("------------------------------");
 }
}
