import java.util.*;

public class ex2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<Integer,Integer> number = new HashMap<>();
        int n=0;
        System.out.println("nhap so luong phan tu");
        n = input.nextInt();
        for (int i = 0; i<n;i++){
            System.out.println("So thu"+i+":");
            int num = input.nextInt();
            int count = number.getOrDefault(num, 0);
            number.put(num, count + 1);
        }
        int max = 0;
        for (Map.Entry<Integer, Integer> entry : number.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
            }
        }
        List<Integer> elementsWithMax = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : number.entrySet()) {
            if (entry.getValue() == max) {
                elementsWithMax.add(entry.getKey());
            }
        }
        for (Map.Entry<Integer, Integer> entry : number.entrySet()) {
            System.out.println(entry.getKey() + " xuat hien: " + entry.getValue());

        }

        System.out.println("Cac phan tu co so lan xuat hien nhieu nhat (" + max + "  lan):");
        for (Integer element : elementsWithMax) {
            System.out.println(element);
        }

    }
}