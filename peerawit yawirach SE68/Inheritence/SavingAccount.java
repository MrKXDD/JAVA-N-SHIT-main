package Inheritence;

public class SavingAccount extends Account {
    int withdrew = 1;
    final int MAXwithdrew = 6;

    public SavingAccount(String accnname) {
        super(accnname);
    }

    @Override
    public void withdraw(double with) {
        if (with > balance) {
            System.out.println("Yo Ain't got no Money");
            return;
        }
        if (withdrew >= MAXwithdrew) {
            System.out.println("This months withdraw quota is out 6/6");
            return;
        }
        balance -= with;
        System.out.println(withdrew);
        System.out.println(balance);
        withdrew++;

    }

}
