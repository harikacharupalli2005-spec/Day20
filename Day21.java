import java.util.Scanner;
public class Day21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();//6
        int current = 0;
        int diff = 2;
        int count = 0;
        for (int i = 1; i <= n; i++) {//1
            System.out.print(current + " ");//0
            current = current + diff;//0+2=2  //
            count++;//0
            if (count == 1 && diff == 2) {//T
                diff = diff + 4;  //6 
                count = 0;
            }
              else if (count == 2) {
                diff = diff + 4;
                count = 0;
            }
        }
    }
}