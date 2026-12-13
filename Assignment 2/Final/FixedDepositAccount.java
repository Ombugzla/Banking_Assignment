package banking.model;
import java.time.LocalDate;
public class FixedDepositAccount extends Account {
 private final double annualInterestRate;
 private final int maturityPeriodMonths;
 private final LocalDate openingDate;
 public FixedDepositAccount(String n,String h,double principal,double rate,int months,LocalDate date){
     super(n,h,principal);
     if(!Double.isFinite(rate)||rate<0||months<=0||date==null||date.isAfter(LocalDate.now()))throw new IllegalArgumentException("Invalid fixed deposit terms");
     annualInterestRate=rate;
     maturityPeriodMonths=months;
     openingDate=date;
 }
 public double getAnnualInterestRate(){
     return annualInterestRate;
 }
 public int getMaturityPeriodMonths(){
     return maturityPeriodMonths;
 }
 public LocalDate getOpeningDate(){return openingDate;}
 public boolean isMatured(){
     return !LocalDate.now().isBefore(openingDate.plusMonths(maturityPeriodMonths));
 }
 @Override
 public boolean withdraw(double amount){
     if(!Double.isFinite(amount)||amount<=0||!isMatured()||amount>balance)
         return false;
     balance-=amount;
     recordTransaction(TransactionType.WITHDRAWAL,amount,"Fixed deposit withdrawal after maturity");
     return true;
 }
 @Override
 public double calculateInterest(){
     return balance*annualInterestRate*(maturityPeriodMonths/12.0);
 }
}
