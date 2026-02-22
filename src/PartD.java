import java.util.Scanner;

public class PartD {
    public static void run(Scanner scanner) {
        System.out.println("====== Частина D. Масив об’єктів ======");
        int studentsCount = 7, gradeBase = 73, variant = 4;
        StudentRecord[] students = new StudentRecord[studentsCount];
        for (int i = 0; i < studentsCount; i++) {
            String name = "Student_" + variant + "_" + i;
            int grade = gradeBase + (i % 5);
            students[i] = new StudentRecord(name, grade);
        }

        System.out.println("4. Масив об'єктів StudentRecord:");
        StudentRecord bestStudent = students[0];
        for (StudentRecord st : students) {
            System.out.println("   " + st);
            if (st.getGrade() > bestStudent.getGrade()) {
                bestStudent = st;
            }
        }
        System.out.println("5. Студент з максимальною оцінкою: " + bestStudent.getName() + " (оцінка "
                + bestStudent.getGrade() + ")");
    }
}
