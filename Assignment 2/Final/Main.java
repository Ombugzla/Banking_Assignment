package banking;
import banking.model.*;
import banking.persistence.DatabaseConnection;
import banking.service.BankService;
import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;
public class Main {
 private static final Scanner IN=new Scanner(System.in);
 private static final BankService BANK=new BankService();
 public static void main(String[] args){
     try(Connection ignored=DatabaseConnection.getConnection()){
         System.out.println("MySQL connected.");
     }
     catch(SQLException e){
         System.err.println("Database connection failed: "+e.getMessage());
         System.err.println("Run database/group5_banking.sql and check DB_URL, DB_USER, DB_PASSWORD.");
         return;
     }
     boolean run=true;
     while(run){menu();
         int c=readInt("Choice: ");
         try{
             switch(c){
                 case 1->savings();
                 case 2->current();
                 case 3->fixed();
                 case 4->deposit();
                 case 5->withdraw();
                 case 6->interest();
                 case 7->credit();
                 case 8->BANK.displayAccount(read("Account number: "));
                 case 9->BANK.displayTransactionHistory(read("Account number: "));
                 case 10->BANK.displayAllAccounts();
                 case 0->{
                     run=false;System.out.println("Goodbye.");
                 }
                 default->System.out.println("Invalid choice.");
             }
         }catch(IllegalArgumentException e){System.out.println("Invalid input: "+e.getMessage());}}}
 
 private static void menu(){
     System.out.println("\n==== BANKING SYSTEM ====\n1 Create Savings Account\n2 Create Current Account\n3 Create Fixed Deposit Account\n4 Deposit\n5 Withdraw\n6 Calculate Interest\n7 Credit Interest\n8 View Account\n9 Transaction History\n10 View All Accounts\n0 Exit");
 }
 private static void savings(){
     String n=read("Account number: "),h=read("Account holder: ");
     double b=num("Opening balance: "),r=num("Annual interest rate (%): ")/100,min=num("Minimum balance: ");
     register(new SavingsAccount(n,h,b,r,min));
 }
 private static void current(){
     String n=read("Account number: "),h=read("Account holder: ");
     double b=num("Opening balance: "),o=num("Overdraft limit: ");
     register(new CurrentAccount(n,h,b,o));}
 private static void fixed(){
     String n=read("Account number: "),h=read("Account holder: ");
     double b=num("Principal: "),r=num("Annual interest rate (%): ")/100;
     int m=readInt("Maturity months: ");
     register(new FixedDepositAccount(n,h,b,r,m,LocalDate.now()));}
 private static void register(Account a){
     System.out.println(BANK.registerAccount(a)?"Account saved to MySQL.":"Registration failed (possibly duplicate account number).");}
 private static void deposit(){
     System.out.println(BANK.deposit(read("Account number: "),num("Deposit amount: "))?"Deposit successful.":"Deposit rejected.");}
 private static void withdraw(){
     System.out.println(BANK.withdraw(read("Account number: "),num("Withdrawal amount: "))?"Withdrawal successful.":"Withdrawal rejected by account rules.");}
 private static void interest(){
     double x=BANK.calculateInterest(read("Account number: "));
     if(x<0)System.out.println("Account not found.");
     else System.out.printf("Calculated interest: KSh %.2f%n",x);}
 private static void credit(){
     System.out.println(BANK.creditInterest(read("Account number: "))?"Interest credited.":"Interest could not be credited.");}
 private static String read(String p){
     System.out.print(p);return IN.nextLine().trim();}
 private static double num(String p){
     while(true){
         try{System.out.print(p);
             double x=Double.parseDouble(IN.nextLine().trim());
             if(Double.isFinite(x))
                 return x;
         }
         catch(NumberFormatException ignored){}System.out.println("Enter a valid number.");}}
 private static int readInt(String p){
     while(true){
         try{System.out.print(p);
             return Integer.parseInt(IN.nextLine().trim());}
         catch(NumberFormatException e){
             System.out.println("Enter a whole number.");}
     }
 }
}
