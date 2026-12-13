package banking.model;
public class CurrentAccount extends Account {
 private final double overdraftLimit;
 public CurrentAccount(String n,String h,double opening,double limit){
     super(n,h,opening);
     if(!Double.isFinite(limit)||limit<0)throw new IllegalArgumentException("Invalid overdraft limit");
     overdraftLimit=limit;
 }
 public double getOverdraftLimit(){
     return overdraftLimit;
 }
 @Override
 public boolean withdraw(double amount){
     if(!Double.isFinite(amount)||amount<=0||balance-amount < -overdraftLimit)
         return false;
     balance-=amount;
     recordTransaction(TransactionType.WITHDRAWAL,amount,"Current account withdrawal");
     return true;
 }
 @Override 
 public double calculateInterest(){
     return 0.0;
 }
}
