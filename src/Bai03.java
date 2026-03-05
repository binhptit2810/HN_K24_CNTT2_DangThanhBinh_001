import java.util.Scanner;
import java.util.Stack;

public class Bai03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Mời bạn nhập vào 1 số ");
        int number = sc.nextInt();
        if(number <= 0){
            return;
        }
        Stack<Integer> stack = new Stack<>();
        while (number > 0){
            stack.push(number % 2);
            number = number / 2;
        }
        System.out.println("số sau khi biến đổi thành nhị phân là : ");
        while (!stack.isEmpty()){
            System.out.print(stack.pop());
        }
    }
}
