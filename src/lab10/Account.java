package lab10;

public class Account implements Comparable<Account> {
	private int id;
	private double balance;
	private String owner;
public Account (int id, double balance, String owner) {
	this.id = id;
	this.balance = balance;
	this.owner = owner;
}
public void withdraw(double amount) {
	if(amount < balance) {
	throw new IllegalArgumentException("Insufficient funds!"); }
	balance -= amount;
}
public void deposit(double amount) {
	balance += amount;
}
public void close() {
	System.out.println("Account " + id + " is closed.");
}
public String getDetails() {
	return String.format("Account ID: %d | Balance: £%.2f | Owner: %s", id, balance, owner);
}
@Override
public int compareTo(Account o) {
	
	return Double.compare(this.balance, o.balance);
}
}
