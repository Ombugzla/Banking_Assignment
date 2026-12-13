package banking.model;
import java.time.LocalDateTime;
import java.util.UUID;
public class Transaction {
 private final String transactionId;
 private final TransactionType transactionType; 
 private final double amount;
 private final LocalDateTime dateTime;
 private final String description;
 public Transaction(TransactionType type,double amount,String description){
     this(UUID.randomUUID().toString(),type,amount,LocalDateTime.now(),description);
 }
 public Transaction(String id,TransactionType type,double amount,LocalDateTime time,String description){
     if(id==null||id.isBlank()||type==null||time==null||!Double.isFinite(amount)||amount<=0)throw new IllegalArgumentException("Invalid transaction data");
     this.transactionId=id;
     this.transactionType=type;
     this.amount=amount;
     this.dateTime=time;
     this.description=description==null?"":description;
 }
 public String getTransactionId(){
     return transactionId;
 } public TransactionType getTransactionType(){
     return transactionType;
 }
 public double getAmount(){
     return amount;
 } public LocalDateTime getDateTime(){
     return dateTime;
 } public String getDescription(){
     return description;
 }
 @Override 
 public String toString(){
     return String.format("%s | %-15s | KSh %.2f | %s | %s",transactionId,transactionType,amount,dateTime,description);}
}
