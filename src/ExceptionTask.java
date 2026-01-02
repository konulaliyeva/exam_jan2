import java.util.Scanner;

class DivisionException extends RuntimeException {
    public DivisionException(String message) {
        super(message);
    }
}

public class ExceptionTask {
    public static int divide(int a, int b) {
        if (b == 0) {
            throw new DivisionException("Cannot divided by zero");
        }
        return a / b;
    }
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter numbers: ");
        int a = input.nextInt();
        int b = input.nextInt();
        try {
            int res =  divide(a ,b);
            System.out.println(res);
        }
        catch (DivisionException e) {
            System.out.println(e.getMessage());
        }
        }
  }




