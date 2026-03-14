import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager
{
private static final String FILE_NAME = "khatabook_data.csv";

	// 1. SAVE DATA to the file
	public static void saveTransactions(List<Transaction> transactions)
	{
	
	try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME)))
	{
	for (Transaction t : transactions) 
	{
	writer.write(t.toCSV()); // Uses your handy toCSV method!
	writer.newLine();// Moves to the next line
	}
	} catch (IOException e)
	{
	System.out.println("Error saving data: " + e.getMessage());
	}
	
	}

	// 2. LOAD DATA from the file
	public static List<Transaction> loadTransactions()
	{
	List<Transaction> transactions = new ArrayList<>();
	File file = new File(FILE_NAME);

	if (!file.exists())
	{
	return transactions; 
	}

	try (BufferedReader reader = new BufferedReader(new FileReader(file)))
	{
	String line;
	while ((line = reader.readLine()) != null)
	{
	String[] parts = line.split(","); // Break the CSV apart
	if (parts.length == 5)
	{
	String id = parts[0];
	String name = parts[1];
	double amount = Double.parseDouble(parts[2]);
	boolean isCredit = Boolean.parseBoolean(parts[3]);
	String date = parts[4];

	Transaction t = new Transaction(id, name, amount, isCredit, date);
	transactions.add(t);
	}
	}
	} catch (IOException | NumberFormatException e)
	{
	System.out.println("Error loading data: " + e.getMessage());
	}

	return transactions;
	}
	
}