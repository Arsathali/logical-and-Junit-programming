import java.util.Scanner;

public class Fibanocci {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int first = 0;
        int second = 1;

        System.out.print(first+" ");
        System.out.print(second+" ");

        for(int i=3; i<=N; i++){
            System.out.print(first+second+" ");
            int temp = first;
            first = second;
            second = temp+second;
        }
    }
}
