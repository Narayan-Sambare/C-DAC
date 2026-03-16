// Q2. Create a class called BankAccount with the following data members:
// 1. accountNumber (int)
// 2. accountHolderName(String)
// 3. balance(double)

// Implement getter and setter 
// Deposit method:
// withdraw method:
// displayAccountDetails method:

// Implement a menu-driven program
// 1. Deposit money into an existing account.
// 2. Withdraw money from an existing account
// 3. Display the account details.
// 4. Exit the program. . 

import java.util.*;

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> list = new ArrayList<>();
        do{
            System.out.println("\n========================================\n1.Deposit money into an existing account\n2.Withdraw money from an existing account\n3.Display the account details.\n4.Add new Account.\n5.Exit the program.");
        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                if(list.size()>0)
                {
                    System.out.print("Enter Account number :");
                    int ac=sc.nextInt();
                    for(Object obj :list)
                    {
                        BankAccount st = (BankAccount) obj;
                        if(st.getAccountNumber()==ac)
                        {
                            System.out.print("Enter the amount :");
                            double amount=sc.nextDouble();
                            st.deposit(amount);
                            break;
                        }
                        else{
                            System.out.print("account not fount");
                        }
                    }
               
                }else
                {
                    System.out.print("There is no account open");
                }
                break;
            case 2:
                 if(list.size()>0)
                {
                    System.out.print("Enter Account number :");
                    int ac=sc.nextInt();
                    for(Object obj :list)
                    {
                        BankAccount st = (BankAccount) obj;
                        if(st.getAccountNumber()==ac)
                        {
                            System.out.print("Enter the amount :");
                            double amount=sc.nextDouble();
                            st.withdraw(amount);
                            break;
                        }
                        else{
                            System.out.print("account not fount");
                        }
                    }
                }else
                {
                    System.out.print("There is no account open");
                }
                break;
            case 3:
                System.out.println("==============All Account  Information=============");
                for (Object obj : list) {
                    BankAccount st = (BankAccount) obj;
                    System.out.println("\nAccount Holder Name : " + st.getAccountHolderName() + "\tAccount Number : " + st.getAccountNumber() + "\tBalance : "
                            + st.getBalance());
                }
                break;
            case 4:
                System.out.println("==============Enter Account Information=============");
                sc.nextLine();
                System.out.println("Enter Account Holder Name : ");
                String name = sc.nextLine();
                System.out.println("Enter Account number: ");
                int accountNo = sc.nextInt();
                System.out.println("Enter initial balane : ");
                double bal = sc.nextFloat();
                BankAccount b = new BankAccount(name, accountNo, bal);
                list.add(b);
                break;
            case 5:
                return;
            default:
                break;
        }
        }while(true);
    }
}

class BankAccount {
    private String accountHolderName;
    private int accountNumber;
    private double balance;
    BankAccount() {}
    BankAccount(String name, int accNo, double balance) {
        this.accountHolderName = name;
        this.accountNumber = accNo;
        this.balance = balance;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    public void setAccountHolderName(String n) {
        this.accountHolderName = n;
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumbar(int n) {
        this.accountNumber = n;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double n) {
        this.balance = n;
    }
    public void withdraw(double amount)
    {
        if(amount<=this.getBalance())
        {
            System.out.println("total balance : "+this.getBalance());
            this.setBalance(this.getBalance()-amount);
            System.out.println("now after widro available balance : "+this.getBalance());
        }
        else{
            System.out.println("insufficient balance");
        }
    }
    public void deposit(double amount)
    {
        
            System.out.println("total balance : "+this.getBalance());
            this.setBalance(this.getBalance()+amount);
            System.out.println("now after deposit available balance : "+this.getBalance());
       
    }
    public void display(ArrayList list)
    {
        if(list.size()>0)
        {
            for(Object obj: list)
            {
                BankAccount b=(BankAccount)obj;
                System.out.println("\nAccount Holder Name : "+b.getAccountHolderName()+"\nAccount Number : "+b.getAccountNumber()+"\nBalance : "+b.getBalance());
            }
        }else
        {
            System.out.println("Zero account ");
        }
    }
}