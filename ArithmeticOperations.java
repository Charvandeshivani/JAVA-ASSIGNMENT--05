class ArithmeticOperations {
    public static void main(String[] args) {
        int a = 20;
        int b = 0;

        int c = a + b;
        int d = a - b;
        int s = a * b;

        System.out.println("Addition is: " + c);
        System.out.println("Subtraction is: " + d);
        System.out.println("Multiplication is: " + s);

        try {
            int r = a / b;  
            System.out.println("Division is: " + r);
        } catch (ArithmeticException e) {
            System.out.println("Division not possible (cannot divide by zero).");
        }
    }
}
