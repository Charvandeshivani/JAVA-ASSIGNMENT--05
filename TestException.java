public class TestException {
    public static void main(String[] args) {
        String n = null;
        try {
            System.out.println(n.length());
        } catch (Exception e) {
            System.out.println("Exception caught");
        }
    }
}
