class Shree {
    public static void main(String[] args) {
        try {
            String s = "Shivani ";
            char c = s.charAt(123);  
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("String is out of bound Exception");
        }
    }
}
