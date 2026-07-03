public class CashRegister {
    private double purchase;
    private double payment;
    private int itemCount;

    // Constructor
    public CashRegister() {
        purchase = 0;
        payment = 0;
        itemCount = 0;
    }

    // Records a purchase
    public void recordPurchase(double amount) {
        purchase += amount;
        itemCount++;
    }

    // Receives payment
    public void receivePayment(double amount) {
        payment += amount;
    }

    // Returns change
    public double giveChange() {
        double change = payment - purchase;
        purchase = 0;
        payment = 0;
        return change;
    }

    // (a) Returns the number of purchases recorded
    public int getItemCount() {
        return itemCount;
    }

    // (b) Returns the total number of purchases in all CashRegister objects
    public static int countTotal(CashRegister[] registers) {
        int total = 0;

        for (CashRegister register : registers) {
            total += register.getItemCount();
        }

        return total;
    }

    // toString() method
    @Override
    public String toString() {
        return "Purchase = " + purchase + ", Payment = " + payment
                + ", Item Count = " + itemCount;
    }

    // Main method to test
    public static void main(String[] args) {
        CashRegister c1 = new CashRegister();
        c1.recordPurchase(100);
        c1.recordPurchase(50);

        CashRegister c2 = new CashRegister();
        c2.recordPurchase(200);
        c2.recordPurchase(150);
        c2.recordPurchase(25);

        CashRegister[] registers = {c1, c2};

        System.out.println("Register 1 Items: " + c1.getItemCount());
        System.out.println("Register 2 Items: " + c2.getItemCount());
        System.out.println("Total Items: " + CashRegister.countTotal(registers));
    }
}