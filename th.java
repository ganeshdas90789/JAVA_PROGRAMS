public class th {
    public static void main(String[] args) {

        int a = 10, b = 0, c;
        try {
            c = a / b;
            System.out.println("eligibility");

        } catch (Exception e) {
            System.out.println(e);

        } finally {
            System.out.println("regardless");
        }
    }

}
