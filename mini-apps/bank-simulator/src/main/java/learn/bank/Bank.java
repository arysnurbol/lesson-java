package learn.bank;

public class Bank {
    public void transfer(Account from, Account to, long amount) {
        if (amount < 1) {
            throw new IllegalArgumentException("Сома кемінде 1 болуы керек: " + amount);
        }
        if (from.getBalance() < amount) {
            throw new IllegalStateException("Шотта ақша жетпейді");
        }

        from.withdraw(amount);
        to.deposit(amount);
    }
}
