import java.util.Scanner;
public class conditionalStatements {
  public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter three numbers:");
  int a = sc.nextInt();
  int b = sc.nextInt();
  int c = sc.nextInt();
    if (a < b) {
      if (b < c) System.out.println("C is greatest of all three");
      else System.out.println("b is greatest of all three ");
    }
    else {
      if (a < c) System.out.println("C is greatest of all three");
      else System.out.println("C is greatest of all three ");
    }
    }
  }