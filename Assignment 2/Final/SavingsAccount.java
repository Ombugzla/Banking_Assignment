package banking.model;
public class SavingsAccount extends Account {
 private final double annualInterestRate,minimumBalance;
 public SavingsAccount(String n,String h,double opening,double rate,double minimum){
     super(n,h,opening);
     if(!Double.isFinite(rate)||rate<0||!Double.isFinite(minimum)||minimum<0)throw new IllegalArgumentException("Invalid savings policy");
     annualInterestRate=rate;
     minimumBalance=minimum;
 }
 public double getAnnualInterestRate(){
     return annualInterestRate;
 } 
 public double getMinimumBalance(){
     return minimumBalance;
 }
 @Override 
 public boolean withdraw(double amount){
     if(!Double.isFinite(amount)||amount<=0||balance-amount<minimumBalance)
         return false;
     balance-=amount;
     recordTransaction(TransactionType.WITHDRAWAL,amount,"Savings withdrawal");
     return true;
 }
 @Override
 public double calculateInterest(){
     return balance*annualInterestRate;
 }
}
