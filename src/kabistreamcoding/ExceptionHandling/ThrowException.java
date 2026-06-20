package kabistreamcoding.ExceptionHandling;

public class ThrowException {
    public static void main(String[] args) {

        int balance = 5000;
        int withdrawAmount = 7000;

        try {
            if (withdrawAmount > balance) {
                throw new Exception("Insufficient balance");
            }

            balance = balance - withdrawAmount;
            System.out.println("Transaction successful. Remaining balance: " + balance);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues...");
    }

    }

