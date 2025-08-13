import java.util.Scanner;

public class conditionalStatements {    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter two number:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a < b) {
            System.out.println("b is greater to a");
        }else if (a > b) {
            System.out.println("a is greater to b");
        }else {
            System.out.println("a is equal to b");
        }

        }
}

    
