// Name: KUPUALOR RAPHAEL DELALI | Student ID: 22491242 | Question: Q1 (Encapsulation)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        System.out.println("Valid deposit: " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(200.0, "0000"));
        System.out.println("Valid withdraw (500): " + ama.withdraw(500.0, "1234"));
        System.out.println("Transfer 1500 to Kwame: " + ama.transfer(kwame, 1500.0, "1234"));
        System.out.println("Withdraw > balance: " + ama.withdraw(99999.0, "1234"));
        System.out.println("Withdraw > daily limit (3500): " + ama.withdraw(3500.0, "1234"));
        System.out.println("Change PIN (1234 -> 9999): " + ama.changePin("1234", "9999"));
        System.out.println("Withdraw with new PIN (200): " + ama.withdraw(200.0, "9999"));

        try {
            new MoMoWallet("Bad Phone", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println(ama + " | Txns: " + ama.getTransactionCount());
        System.out.println(kwame + " | Txns: " + kwame.getTransactionCount());
    }
}