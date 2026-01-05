public class jp {

    public static void main(String[] args) {
        int a = 12;
        int z = 0;
        while (a > 0) {
            int x = a % 10;
            z = z * 10 + x;
            a = a / 10;

        }
        System.out.println("the reverse of the number" + z);

    }
}