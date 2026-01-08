package Inheritence;


public class CheckingAccount extends Account {

    public CheckingAccount(String accnname){
        super(accnname);
    }

    @Override
    public void withdraw(double with){
        
        if (with > balance) {
            System.out.println("Yo Ain't got no Money");
        }else{
            balance -= with;
            System.out.println(balance);
        }
        
    }
}
