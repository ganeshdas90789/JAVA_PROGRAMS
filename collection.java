import java.util.ArrayList;

public class collection {
    public static void main(String[] args) {

        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 1; i <= 5; i++) {
            // arrayList.add(i);
            // System.out.println(arrayList);
            arrayList.remove(3);
            System.out.println(arrayList);

        }
    }

}
