package banking.persistence;
import banking.model.*; import java.sql.SQLException; import java.util.*;
public interface BankRepository {void insertAccount(Account a)throws SQLException; Optional<Account> findAccount(String n)throws SQLException; List<Account> findAllAccounts()throws SQLException; void persistOperation(Account a,Transaction tx)throws SQLException;}
