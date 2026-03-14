import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;
import java.util.UUID;

public class Main 
{
private static List<Transaction> transactionList;
private static DefaultTableModel tableModel;
private static JTable table;
private static TableRowSorter<DefaultTableModel> sorter;

// Summary Labels
private static JLabel balanceLabel;
private static JLabel totalCreditLabel;
private static JLabel totalDebitLabel;

// Inputs
private static JTextField nameField;
private static JTextField amountField;
private static JComboBox<String> typeBox;
private static JTextField searchField;

// Theme Colors
private static final Color BG_COLOR = new Color(44, 62, 80);  // Midnight Blue
private static final Color TABLE_BG = new Color(52, 73, 94);  // Lighter Blue
private static final Color HEADER_BG = new Color(15, 22, 30); // Very Dark Blue (New!)
private static final Color TEXT_COLOR = new Color(0, 0, 0);//Black
private static final Color GREEN_ACCENT = new Color(46, 204, 113);
private static final Color RED_ACCENT = new Color(231, 76, 60);
private static final Color SELECTION_COLOR = new Color(26, 188, 156); // Turquoise

public static void main(String[] args) 
{
try 
{
UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
} catch (Exception e) 
{ 
e.printStackTrace(); 
}

SwingUtilities.invokeLater(() -> createAndShowGUI());
}

private static void createAndShowGUI() 
{
transactionList = FileManager.loadTransactions();

JFrame frame = new JFrame("Khatabook Local - PC Edition");
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setSize(1050, 750); // Made it slightly wider for the new column
frame.getContentPane().setBackground(BG_COLOR);
frame.setLayout(new BorderLayout(20, 20));
((JPanel)frame.getContentPane()).setBorder(new EmptyBorder(20, 20, 20, 20));


// 1. TOP PANEL (Stats Banner + Search)

JPanel topPanel = new JPanel(new BorderLayout(10, 10));
topPanel.setOpaque(false);

// Stats Banner
JPanel statsPanel = new JPanel(new GridLayout(1, 3, 10, 0));
statsPanel.setOpaque(false);

totalCreditLabel = new JLabel("Total Got: ₹0.00", SwingConstants.LEFT);
totalCreditLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
totalCreditLabel.setForeground(GREEN_ACCENT);

balanceLabel = new JLabel("Net Balance: ₹0.00", SwingConstants.CENTER);
balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
balanceLabel.setForeground(TEXT_COLOR);

totalDebitLabel = new JLabel("Total Gave: ₹0.00", SwingConstants.RIGHT);
totalDebitLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
totalDebitLabel.setForeground(RED_ACCENT);

statsPanel.add(totalCreditLabel);
statsPanel.add(balanceLabel);
statsPanel.add(totalDebitLabel);

// Search Bar
JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
searchPanel.setOpaque(false);
JLabel searchLabel = new JLabel("Search: ");
searchLabel.setForeground(TEXT_COLOR);
searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
searchField = new JTextField(20);
searchField.setBackground(TABLE_BG);
searchField.setForeground(TEXT_COLOR);
searchField.setCaretColor(TEXT_COLOR);

searchPanel.add(searchLabel);
searchPanel.add(searchField);

topPanel.add(statsPanel, BorderLayout.CENTER);
topPanel.add(searchPanel, BorderLayout.SOUTH);
frame.add(topPanel, BorderLayout.NORTH);


// 2. CENTER PANEL (Custom Table with New Column)

// "Running Bal (₹)" columns array
String[] columns = {"ID", "Name", "Amount (₹)", "Type", "Date", "Running Bal (₹)"};
tableModel = new DefaultTableModel(columns, 0);
table = new JTable(tableModel);

// Table Styling
table.setBackground(TABLE_BG);
table.setGridColor(BG_COLOR);
table.setRowHeight(35);
table.setFont(new Font("Segoe UI", Font.BOLD, 14)); // Made text bold to make colors pop
table.setSelectionBackground(SELECTION_COLOR);
table.setSelectionForeground(Color.WHITE);

// Header Styling (Darker Background)
table.getTableHeader().setBackground(HEADER_BG); 
table.getTableHeader().setForeground(TEXT_COLOR);
table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
table.getTableHeader().setBorder(BorderFactory.createLineBorder(BG_COLOR));

// --- THE MAGIC COLOR RENDERER ---
DefaultTableCellRenderer customColorRenderer = new DefaultTableCellRenderer() {
@Override
public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) 
{
Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

// If the user clicks a row, keep it white so it's readable
if (isSelected) 
{
c.setBackground(SELECTION_COLOR);
c.setForeground(Color.WHITE);
} 
else 
{
c.setBackground(TABLE_BG);

// Find out if this specific row is Credit or Debit
int modelRow = table.convertRowIndexToModel(row);
String type = table.getModel().getValueAt(modelRow, 3).toString();

// Color the text based on the type
if (type.equals("CREDIT")) 
{
c.setForeground(GREEN_ACCENT);
} 
else 
{
c.setForeground(RED_ACCENT);
}
}
return c;
}
};

// Apply this color rule to all columns in the table
for (int i = 0; i < table.getColumnCount(); i++) 
{
table.getColumnModel().getColumn(i).setCellRenderer(customColorRenderer);
}

sorter = new TableRowSorter<>(tableModel);
table.setRowSorter(sorter);

refreshTable();

JScrollPane scrollPane = new JScrollPane(table);
scrollPane.setBorder(BorderFactory.createEmptyBorder());
scrollPane.getViewport().setBackground(BG_COLOR);
frame.add(scrollPane, BorderLayout.CENTER);


// 3. BOTTOM CONTAINER (Inputs & Buttons)

JPanel bottomContainer = new JPanel(new GridLayout(2, 1, 10, 10));
bottomContainer.setOpaque(false);

JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
inputPanel.setOpaque(false);
TitledBorder border = BorderFactory.createTitledBorder("Manage Transactions");
border.setTitleColor(TEXT_COLOR);
inputPanel.setBorder(border);

nameField = new JTextField(12);
amountField = new JTextField(8);
typeBox = new JComboBox<>(new String[]{"Got (Credit)", "Gave (Debit)"});

JLabel lblName = new JLabel("Name:"); lblName.setForeground(TEXT_COLOR);
JLabel lblAmt = new JLabel("Amount:"); lblAmt.setForeground(TEXT_COLOR);

inputPanel.add(lblName); inputPanel.add(nameField);
inputPanel.add(lblAmt); inputPanel.add(amountField);
inputPanel.add(typeBox);

JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
buttonPanel.setOpaque(false);

JButton addButton = createStyledButton("Add Entry", GREEN_ACCENT);
JButton deleteButton = createStyledButton("Delete Entry", RED_ACCENT);
JButton editButton = new JButton("Edit Selected");
JButton updateButton = new JButton("Save Changes");

buttonPanel.add(addButton);
buttonPanel.add(editButton);
buttonPanel.add(updateButton);
buttonPanel.add(deleteButton);

bottomContainer.add(inputPanel);
bottomContainer.add(buttonPanel);
frame.add(bottomContainer, BorderLayout.SOUTH);

// --- SEARCH LOGIC -----
searchField.addKeyListener(new java.awt.event.KeyAdapter() 
{
public void keyReleased(java.awt.event.KeyEvent evt) 
{
String text = searchField.getText();
if (text.trim().length() == 0) sorter.setRowFilter(null);
else sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
}
});

// --- BUTTON ACTIONS -------
addButton.addActionListener(e -> {
if(validateInputs()) {
String id = UUID.randomUUID().toString().substring(0, 8);
Transaction t = new Transaction(id, nameField.getText(), Double.parseDouble(amountField.getText()), typeBox.getSelectedIndex() == 0);
transactionList.add(t);
saveAndRefresh();
clearInputs();
}
});

deleteButton.addActionListener(e -> {
int viewIndex = table.getSelectedRow();
if (viewIndex != -1) 
{
int modelIndex = table.convertRowIndexToModel(viewIndex);
if (JOptionPane.showConfirmDialog(frame, "Delete this record?", "Confirm", 0) == 0) {
transactionList.remove(modelIndex);
saveAndRefresh();
}
}
});

editButton.addActionListener(e -> {
int viewIndex = table.getSelectedRow();
if (viewIndex != -1) 
{
int modelIndex = table.convertRowIndexToModel(viewIndex);
Transaction t = transactionList.get(modelIndex);
nameField.setText(t.getContactName());
amountField.setText(String.valueOf(t.getAmount()));
typeBox.setSelectedIndex(t.isCredit() ? 0 : 1);
}
});

updateButton.addActionListener(e -> {
int viewIndex = table.getSelectedRow();
if (viewIndex != -1 && validateInputs()) 
{
int modelIndex = table.convertRowIndexToModel(viewIndex);
Transaction old = transactionList.get(modelIndex);
transactionList.set(modelIndex, new Transaction(old.getId(), nameField.getText(), Double.parseDouble(amountField.getText()), typeBox.getSelectedIndex() == 0, old.getDate()));
saveAndRefresh();
clearInputs();
}
});

frame.setLocationRelativeTo(null);
frame.setVisible(true);
}

private static JButton createStyledButton(String text, Color bg) 
{
JButton btn = new JButton(text);
btn.setBackground(bg);
btn.setForeground(Color.WHITE);
btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
btn.setFocusPainted(false);
btn.setPreferredSize(new Dimension(140, 40));
return btn;
}

private static void saveAndRefresh() 
{
FileManager.saveTransactions(transactionList);
refreshTable();
}

// REFRESH LOGIC (Calculates Balance Column & Stats)
private static void refreshTable() 
{
tableModel.setRowCount(0);

double totalCredit = 0;
double totalDebit = 0;
double runningBalance = 0;

for (Transaction t : transactionList) 
{
// Updates our math variables
if (t.isCredit()) 
{
totalCredit += t.getAmount();
runningBalance += t.getAmount();
} 
else 
{
totalDebit += t.getAmount();
runningBalance -= t.getAmount();
}

// Adds the row, including the new Running Balance math at the end
tableModel.addRow(new Object[]{
t.getId(), 
t.getContactName(), 
String.format("%.2f", t.getAmount()), // Formats to 2 decimal places
t.isCredit() ? "CREDIT" : "DEBIT", 
t.getDate(),
String.format("%.2f", runningBalance) // The New 6th Column!
});
}

// Updates all three top labels
balanceLabel.setText(String.format("Net Balance: ₹%.2f", runningBalance));
balanceLabel.setForeground(runningBalance >= 0 ? GREEN_ACCENT : RED_ACCENT);

totalCreditLabel.setText(String.format("Total Got: ₹%.2f", totalCredit));
totalDebitLabel.setText(String.format("Total Gave: ₹%.2f", totalDebit));
}

private static boolean validateInputs() 
{
try 
{
if (nameField.getText().isEmpty()) return false;
Double.parseDouble(amountField.getText());
return true;
} catch (Exception e) 
{ 
return false; 
}
}

private static void clearInputs() 
{
nameField.setText("");
amountField.setText("");
nameField.requestFocus();
}
}