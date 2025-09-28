package windowhandles;
public class MirrorReverseTriangle2 {
    public static void main(String[] args) {
        int n = 5; // number of rows
 
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n; j++) {
                if (j <= n - i) {
                    System.out.print("  "); // print spaces
                } else {
                    System.out.print("* "); // print stars
                }
            }
            System.out.println(); // new line
        }
    }
}