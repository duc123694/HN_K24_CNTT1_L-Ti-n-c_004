import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ex1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<String> students = new ArrayList();
        int studentSize =0;
        System.out.println("nhap so luong sinh vien: ");
        studentSize = input.nextInt();
        input.nextLine();
        for (int i =0; i<studentSize;i++){
            String newStudent;
            System.out.println("sinh vien thư "+ i+":");
            newStudent = input.nextLine();
            students.add(newStudent);
        }
        String longestName = "";
        String regex = "^A.*";
        Pattern pattern = Pattern.compile(regex);
        int maxLength =0;
        int startingNameCount = 0;
        for (String student : students){
            if (student.length()>maxLength){
                maxLength= student.length();
                longestName = student;
            }
            Matcher matcher = pattern.matcher(student);
            if (matcher.matches()){
                startingNameCount++;
            }
        }
        System.out.println("Longest name: " + longestName);
        Collections.sort(students);
        System.out.println("Sorted List");
        for (String student :students){
            System.out.println(student+"");
        }
        System.out.println("Number of names starting with A:" + startingNameCount);

    }

}
