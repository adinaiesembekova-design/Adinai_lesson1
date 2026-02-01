import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> studentsList = new ArrayList<>();

        System.out.print("Введите ФИО ученика: ");
        String fullName = scanner.nextLine();

        System.out.print("Введите количество предметов: ");
        int count = scanner.nextInt();

        int[] grades = new int[count];
        double sum = 0;

        for (int i = 0; i < count; i++) {
            System.out.print("Введите оценку по предмету " + (i + 1) + ": ");
            grades[i] = scanner.nextInt();
            sum += grades[i];
        }

        double average = sum / count;

        String studentInfo = "ФИО: " + fullName +
                ", Кол-во предметов: " + count +
                ", Средний балл: " + average;

        studentsList.add(studentInfo);

        System.out.println("\nДанные сохранены!");
        System.out.println("Список учеников:");

        for (String student : studentsList) {
            System.out.println(student);
        }

        scanner.close();
    }
}