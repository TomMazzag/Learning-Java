public class Bank {
    double balance = 0;
    String name = "";
    final double INTEREST_RATE = 1.03;

    public Bank(int initialBalance, String usersName) {
        balance = initialBalance;
        name = usersName;
    }

    private void addMoney(int amount) {
        balance += amount;
    }

    public void deposit(int amount) {
        addMoney(amount);
        System.out.println("Updated balance: " + balance);
    }

    public void spend(int amount) {
        if (checkUserHasBalance(amount)) {
            System.out.println("You do not have enough money in your account");
            return;
        }

        balance -= amount;
        System.out.println(name + " your updated balance is: " + balance);
    }

    private boolean checkUserHasBalance(int amountToSpend) {
        return amountToSpend > balance;
    }

    public void addInterest() {
        double balanceAfterInterest = balance * INTEREST_RATE;
        balance = Math.round(balanceAfterInterest * 100.0) / 100.0;

        System.out.println("Balance after added interest: " + balance);
    }
}

