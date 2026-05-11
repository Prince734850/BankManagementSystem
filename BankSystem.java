import java.util.*;

class Account {
    int accNo;
    String name;
    double balance;

    Account(int accNo, String name) {
        this.accNo = accNo;
        this.name = name;
        this.balance = 0;
    }

    void deposit(double amount) {
        if(amount > 0)
            balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
        } else {
            System.out.println("Invalid or insufficient balance");
        }
    }
}

public class BankSystem {
    static ArrayList<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Accounts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter acc no: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    accounts.add(new Account(accNo, name));
                    System.out.println("Account created!");
                    break;

                case 2:
                    System.out.print("Enter acc no: ");
                    int a1 = sc.nextInt();
                    for (Account a : accounts) {
                        if (a.accNo == a1) {
                            System.out.print("Enter amount: ");
                            a.deposit(sc.nextDouble());
                            System.out.println("Deposited!");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter acc no: ");
                    int a2 = sc.nextInt();
                    for (Account a : accounts) {
                        if (a.accNo == a2) {
                            System.out.print("Enter amount: ");
                            a.withdraw(sc.nextDouble());
                        }
                    }
                    break;

                case 4:
                    for (Account a : accounts) {
                        System.out.println(a.accNo + " | " + a.name + " | " + a.balance);
                    }
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}