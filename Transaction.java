import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


// This Model class is representing a single ledger entry

public class Transaction implements Serializable
{
	private String id;
	private String contactName;
	private double amount;
	private boolean isCredit; // true if you get money, false if you give money
	private String date;

	// Constructor starts....
	public Transaction(String id, String contactName, double amount, boolean isCredit)
	{
	this.id = id;
	this.contactName = contactName;
	this.amount = amount;
	this.isCredit = isCredit;

	// This will automatically set the current time when created
	DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	this.date = dtf.format(LocalDateTime.now());
	}

	// Constructor for LOADING existing records from the file
	public Transaction(String id, String contactName, double amount, boolean isCredit, String date) {
	this.id = id;
	this.contactName = contactName;
	this.amount = amount;
	this.isCredit = isCredit;
	this.date = date; // Keeps the original date!
	}

	// Getters and Setters
	public String getId() { return id; }

	public String getContactName() { return contactName; }

	public double getAmount() { return amount; }

	public boolean isCredit() { return isCredit; }

	public String getDate() { return date; }

	// This will converts the transaction to a single comma-separated line
	// This will be perfect for writing directly to a local file

	public String toCSV()
	{
	return id + "," + contactName + "," + amount + "," + isCredit + "," + date;
	}

	@Override
	public String toString()
	{
	String type = isCredit ? "CREDIT (Got)" : "DEBIT (Gave)";
	return String.format("[%s] %s: ₹%.2f (%s)", date, contactName, amount, type);
	}


	public static void main(String aa[])
	{
	Transaction test = new Transaction("001", "Maaz", 566.0, false);
	System.out.println("----------------------------------------");
	System.out.println("-----KhataBook Testing--------");
	System.out.println("-----Transaction Created------");
	System.out.println(test.toString());
	System.out.println("CSV Format: "+test.toCSV());
	System.out.println("-----------------------------------------");
	}

}