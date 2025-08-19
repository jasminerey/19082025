public class savingsaccounts {
    public double balance;
    public double interestrate = 0.02;
    public String name;

    public void displaycustomer(){
        System.out.println("customer: "+ name);
        System.out.println("balance: "+ balance);
        System.out.println("rate: "+interestrate);
    }
}
