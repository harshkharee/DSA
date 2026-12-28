import java.util.Scanner;

class Solution{
    public void PATTERN2(int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}

public class PATTERN2{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter the value of n:");
        int n= sc.nextInt();

        Solution sol=new Solution();
        sol.PATTERN2(n);
        sc.close();
    }
}