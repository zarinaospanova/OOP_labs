package practice2;

public class StarTriangle {
    private int width=0;

    public StarTriangle(int width) {
        this.width = width;
    }

    @Override
    public String toString() {
        String result = "";

        for (int i = 1; i <= width; i++) {
            for (int j = 1; j <= i; j++) {
                result += "[*]";
            }
            result += "\n";
        }

        return result;
    }
    public static void main(String[] args) {
        StarTriangle small = new StarTriangle(3);
        System.out.println(small.toString()); //small.printTriangle(); without toString
    }
}



