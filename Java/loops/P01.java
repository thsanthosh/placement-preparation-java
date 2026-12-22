import java.util.Scanner;
public class P01 {
    public static void main(String[] args) {
        Scanner out=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = out.nextInt();
        for ( int i=1 ;i<= a;i++){
            System.out.println(i);
        } 
       out.close(); 
    }
}