public class AccountTest {
    public static void main(String[] args) {
        Account acc = new Account("Mthulisi", 1000.0);

        acc.deposit(500.0);           
        acc.withdraw(200.0);          
        acc.withdraw(2000.0);        

        System.out.println("Final Balance: $" + acc.getBalance());
    }
}
