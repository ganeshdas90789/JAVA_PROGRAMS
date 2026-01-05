public class cuboid {
    int width;
    int height;
    int depth;

    cuboid(int width, int height, int depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
        System.out.println(width + "" + height + "" + depth);

    }

    public static void main(String[] args) {
        cuboid cd = new cuboid(100, 200, 300);
        //

    }

}
