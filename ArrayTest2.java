class ArrayTest2 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        System.out.println("First element: " + arr[0]);

        try {
            
            System.out.println("Accessing index 5: " + arr[5]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Can't do this operation: " + ex);
        }

        System.out.println("Program continues after handling error...");
    }
}
