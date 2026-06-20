package kabistreamcoding.ExceptionHandling;

class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}


public class CustomExceptionExample {

    static void withdraw(int balance, int amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Not enough balance");
        }
        System.out.println("Withdrawal successful");
    }

    public static void main(String[] args) {

        int balance = 5000;

        try {
            withdraw(balance, 7000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues...");
    }
    }

