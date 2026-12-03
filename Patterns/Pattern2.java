package Patterns;
import java.util.*;
public class Pattern2{
    public static void main(String args[]){
              Scanner sc=new Scanner(System.in);
             int n=sc.nextInt();
             Pattern2 p2=new Pattern2();
             p2.pattern2(n);

    }

    public void pattern2(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

