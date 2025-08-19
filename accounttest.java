public class accounttest {
    public static void main(String[] args) {

        savingsaccounts sa0001 = new savingsaccounts();
        sa0001.balance = 1000;
        sa0001.name = "Jasmine";
        sa0001.interestrate = 0.02;
        sa0001.displaycustomer ();

        System.out.println();

        savingsaccounts sa0002 = new savingsaccounts();
        sa0002.balance = 2000;
        sa0002.name = "Reynatha";
        sa0002.displaycustomer();
    }
}
