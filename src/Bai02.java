import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

public class Bai02 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
            System.out.println("Mời bạn nhập vào 1 số lớn hơn 0 và nhỏ hơn 100");
            int n = sc.nextInt();
            if(n <= 0 || n >= 100){
                System.out.println("Lỗi số nhập vào");
                return;
            }
            Map<Integer, Integer> map = new HashMap<>();
            for(int i = 0; i < n; i++){
                System.out.println("Mời bạn nhập số  " +( i +1));
                int num =  sc.nextInt();
                if(map.containsKey(num)){
                    map.put(num,map.get(num)+1);
                }else {
                    map.put(num,1);
                }
            }
            for(Map.Entry<Integer, Integer> entry : map.entrySet()){
                System.out.println("Số " + entry.getKey() + " xuất hiện " + entry.getValue());
            }






    }
}
