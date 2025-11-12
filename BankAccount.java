public class BankAccount{
    private int accountNumber;
    private double balance;
    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;

    }
    public double deposit(double amount){
        this.balance += amount;
        return balance;
    }
    public double withdraw(double amount) {
        if (balance >= amount) {
            this.balance -= amount;
            return balance;
        } else {
            System.out.println("Insufficient balance");
            return balance;
        }}

        public void display(){
            System.out.println("account number : " + accountNumber);
            System.out.println("balance : " + balance);
        }
        public static void main (String[]args){
            BankAccount ac1 = new BankAccount(564, 1200);
            ac1.deposit(200);
            ac1.withdraw(100);
            ac1.display();
        }
    }