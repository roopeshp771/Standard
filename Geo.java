import java.util.Scanner;
class Geo{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
       int a = obj.nextInt();
       if(a >=90){
        System.out.println("grade a");
       }
       else if(a >= 80){
        System.out.println("grade b");
       }
       else if(a >= 50){
        System.out.println("grade c");
       }
       else{
        System.out.println("fail");
       }
    }
}