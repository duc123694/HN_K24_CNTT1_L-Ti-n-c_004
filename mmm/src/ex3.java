import java.util.Scanner;
import java.util.Stack;

public class ex3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("nhap 1 so thap phan: ");
        int num = input.nextInt();
        int num1 = num/2;
        int num2 = num%2;

        Stack<Integer> stack = new Stack<>();
        stack.push(num2);
        while (num1 != 0){
            num2 = num1 %2;
            num1 /= 2;
            stack.push(num2);
        }

        while (!stack.isEmpty()){
            System.out.print(stack.pop());
        }
    }
}