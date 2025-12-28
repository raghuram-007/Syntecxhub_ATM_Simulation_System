public class Syntecxhub_ATM_Simulation_System {
    public static void main(String[] args) {

        Syntecxhub_Account userAccount =
            new Syntecxhub_Account(1001, 1234, 5000.00);

        ATM atm = new ATM(userAccount);

        System.out.println("Welcome to ATM Machine");

        int attempts = 3;
        boolean accessGranted = false;

        while (attempts > 0) {
            if (atm.verifyPIN()) {
                System.out.println("PIN Verified. Access Granted.");
                atm.startSession();
                accessGranted = true;
                break;
            } else {
                attempts--;
                System.out.println(
                    "Incorrect PIN. Attempts left: " + attempts
                );
            }
        }

        if (!accessGranted) {
            System.out.println(
                "Account locked due to multiple incorrect PIN attempts."
            );
        }
    }
}
