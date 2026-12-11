class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}

class ExceptionHandlingDemo {

    // Method using throws
    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            // throw keyword
            throw new InvalidAgeException("Age must be 18 or above!");
        } 
        else {
            System.out.println("You are eligible to vote.");
        }
    }

    public static void main(String[] args) {

        int age = 16;

        try {
            System.out.println("Checking age...");
            checkAge(age);
        }

        catch (InvalidAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        finally {
            System.out.println("Finally block executed.");
        }

        System.out.println("Program continues...");
    }
}
