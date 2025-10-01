public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            validateAmount(-50);  
        } catch (MyCustomException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        try {
            validateAmount(100);  
        } catch (MyCustomException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }

    public static void validateAmount(int amount) throws MyCustomException {
        if (amount < 0) {
            throw new MyCustomException("Amount cannot be negative.");
        } else {
            System.out.println("Valid amount: " + amount);
        }
    }
}