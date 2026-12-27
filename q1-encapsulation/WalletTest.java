// Name: Damoah Ebenezer | Student ID: 22488654 | Question 1
public class WalletTest {
    private static void check(String what, boolean result) {
        System.out.println(what + " -> " + (result ? "OK" : "REJECTED"));
    }

    public static void main(String[] args) {
        MoMoWallet esi = new MoMoWallet("Esi Quartey", "0243300110", "4826");
        MoMoWallet kofi = new MoMoWallet("Kofi Mensimah", "0507070909", "1593");

        System.out.println("--- Deposits ---");
        check("Esi deposits 2500", esi.deposit(2500));
        check("Esi deposits -5", esi.deposit(-5));
        check("Esi deposits 0", esi.deposit(0));

        System.out.println("--- Withdrawals ---");
        check("Esi withdraws 100 with the wrong PIN", esi.withdraw(100, "0000"));
        check("Esi withdraws 300", esi.withdraw(300, "4826"));
        check("Esi withdraws -10", esi.withdraw(-10, "4826"));

        System.out.println("--- Transfers ---");
        check("Esi sends 450 to Kofi", esi.transfer(kofi, 450, "4826"));
        check("Esi sends 50 to herself", esi.transfer(esi, 50, "4826"));
        check("Esi sends 50 to null", esi.transfer(null, 50, "4826"));
        check("Kofi withdraws 1000 (he has 450)", kofi.withdraw(1000, "1593"));

        System.out.println("--- Daily limit of " + MoMoWallet.DAILY_LIMIT + " ---");
        esi.deposit(9000);
        System.out.println("Esi has used 750 of her limit and has GHS " + esi.getBalance());
        check("Esi withdraws 4300 (total would be 5050)", esi.withdraw(4300, "4826"));
        check("Esi withdraws 4250 (total exactly 5000)", esi.withdraw(4250, "4826"));
        check("Esi withdraws 1 more", esi.withdraw(1, "4826"));
        check("Esi sends 100 to Kofi (transfers count too)", esi.transfer(kofi, 100, "4826"));

        System.out.println("--- PIN change ---");
        check("Change PIN with a wrong old PIN", esi.changePin("1111", "7777"));
        check("Change PIN to 3 digits", esi.changePin("4826", "777"));
        check("Change PIN to 7777", esi.changePin("4826", "7777"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Wrong Number", "0243300", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("No Zero", "2433001101", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Letters Pin", "0243300111", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(esi + "   transactions: " + esi.getTransactionCount());
        System.out.println(kofi + "   transactions: " + kofi.getTransactionCount());
    }
}
