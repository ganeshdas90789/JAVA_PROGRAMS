public class variables {
    int a = 10; // instance variable
    private int c;
    static double b = 20.5;// static variable

    public static void main(String[] args) {
        boolean c = true;// local variable
        variables vs = new variables();
        System.out.println(vs.a);
        System.out.println(vs.b);
        System.out.println(vs.c);

    }

}
