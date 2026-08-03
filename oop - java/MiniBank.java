import java.util.Scanner;

record BankInfo(String name, String branch)
{
}

enum MenuOption
{
    OPEN_ACCOUNT,
    DEPOSIT,
    WITHDRAW,
    TRANSFER,
    EXIT
}

class Customer
{
    private String name, email, mobile;
    private final String customerId;
    private static int counter = 101;

    public Customer(String name, String email, String mobile)
    {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        customerId = "CUST" + counter++;
    }

    public String getName()
    {
        return name;
    }

    public String getCustomerId()
    {
        return customerId;
    }
}

class Account
{
    private final String accountNumber;
    private String ownerName;
    private long balance;
    private boolean active;
    private static int counter = 1;

    public Account(String ownerName, long balance)
    {
        this.ownerName = ownerName;
        this.balance = balance;
        active = true;
        accountNumber = "AC000" + counter++;
    }

    public Account(String ownerName)
    {
        this(ownerName, 0);
    }

    public void deposit(long amount)
    {
        balance += amount;
    }

    public boolean withdraw(long amount)
    {
        if (amount <= balance)
        {
            balance -= amount;
            return true;
        }
        return false;
    }

    public String getAccountNumber()
    {
        return accountNumber;
    }

    public String getOwnerName()
    {
        return ownerName;
    }

    public long getBalance()
    {
        return balance;
    }
}

public class MiniBank
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        BankInfo bank = new BankInfo("MiniBank", "Anand Branch");
        System.out.println(bank);

        Customer c = new Customer("Marut", "marut@gmail.com", "8200044151");

        Account[] accounts = new Account[3];
        accounts[0] = new Account(c.getName(), 5000);
        accounts[1] = new Account("Hemin");
        accounts[2] = new Account("Kunj", 10000);

        accounts[0].deposit(1000);
        accounts[1].deposit(2000);
        accounts[2].withdraw(3000);

        for (Account a : accounts)
        {
            System.out.println(a.getAccountNumber() + "  " + a.getOwnerName() + "  Balance: ₹" + a.getBalance());
        }

        sc.close();
    }
}