

public class AddTwoPennies implements Runnable {
    AccountUpdate account;

    public AddTwoPennies(AccountUpdate account) {
        this.account = account;
    }

    @Override
    public void run() {
        account.addTwoPennies();
    }
}