package banking;
import banking.model.*;
import java.time.LocalDate;
import java.util.*;
public class BankingModelTest {
 private static int pass,fail;
 public static void main(String[] z){
     SavingsAccount s=new SavingsAccount("S1","Test",5000,.05,1000);
     check("Savings withdrawal preserving minimum",s.withdraw(3000));
     check("Savings withdrawal below minimum rejected",!s.withdraw(1500));
     CurrentAccount c=new CurrentAccount("C1","Test",1000,2000);
     check("Current account may use overdraft",c.withdraw(2500));
     check("Current cannot exceed overdraft",!c.withdraw(1000));
     FixedDepositAccount f=new FixedDepositAccount("F1","Test",10000,.08,12,LocalDate.now());
     check("Fixed deposit locked before maturity",!f.withdraw(100));
     FixedDepositAccount m=new FixedDepositAccount("F2","Test",10000,.08,12,LocalDate.now().minusMonths(13));
     check("Matured fixed deposit can withdraw",m.withdraw(100));
     List<Account> list=new ArrayList<>(List.of(new SavingsAccount("S2","Test",10000,.05,1000),new CurrentAccount("C2","Test",10000,1000),new FixedDepositAccount("F3","Test",10000,.08,12,LocalDate.now().minusMonths(13))));
     check("Savings interest overridden",list.get(0).calculateInterest()==500);
     check("Current interest overridden",list.get(1).calculateInterest()==0);
     check("Fixed interest overridden",list.get(2).calculateInterest()==800);
     check("Polymorphic withdraw dispatch",!list.get(0).withdraw(9500)&&list.get(1).withdraw(10500)&&list.get(2).withdraw(500));
     try{
         s.deposit(-2);check("Invalid deposit rejected",false);
     }
     catch(IllegalArgumentException e){
         check("Invalid deposit rejected",true);
     }System.out.printf("\n%d passed, %d failed%n",pass,fail);
     if(fail>0)throw new AssertionError("Model tests failed");}
 private static void check(String n,boolean ok){
     if(ok){
         pass++;System.out.println("[PASS] "+n);
     }
     else{
         fail++;System.out.println("[FAIL] "+n);
     }
 }
}
