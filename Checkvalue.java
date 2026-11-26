import java.util.Scanner;
public class Checkvalue {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int sq= obj.nextInt();
        if(sq >=0 ){
            System.out.println("positive");
        }
        else{
            System.out.println("negative");
        }
    }
}
