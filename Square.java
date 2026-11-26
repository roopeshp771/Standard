import java.util.Scanner;
public class Square {
    static int square(int a){
        return a*a;
    }
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int a = obj.nextInt();
        int result = square(a);
        System.out.println(result);
    }
}
