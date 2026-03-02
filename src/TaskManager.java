import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("=== مرحباً بك في نظام إدارة المهام ===");

        do {
            System.out.println("\n--- القائمة الرئيسية ---");
            System.out.println("1. إضافة مهمة جديدة");
            System.out.println("2. عرض جميع المهام");
            System.out.println("3. حذف مهمة");
            System.out.println("4. خروج");
            System.out.print("اختر رقم (1-4): ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("أدخل المهمة الجديدة: ");
                    String newTask = scanner.nextLine();
                    tasks.add(newTask);
                    System.out.println("✓ تم إضافة المهمة بنجاح!");
                    break;

                case 2:
                    System.out.println("\n--- قائمة المهام ---");
                    if(tasks.isEmpty()) {
                        System.out.println("لا توجد مهام حالياً.");
                    } else {
                        for(int i = 0; i < tasks.size(); i++) {
                            System.out.println((i+1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case 3:
                    if(tasks.isEmpty()) {
                        System.out.println("لا توجد مهام للحذف.");
                    } else {
                        System.out.print("أدخل رقم المهمة المراد حذفها: ");
                        int taskNumber = scanner.nextInt();
                        if(taskNumber > 0 && taskNumber <= tasks.size()) {
                            String removedTask = tasks.remove(taskNumber - 1);
                            System.out.println("✓ تم حذف المهمة: " + removedTask);
                        } else {
                            System.out.println("✗ رقم غير صحيح!");
                        }
                    }
                    break;

                case 4:
                    System.out.println("✓ شكراً لاستخدام النظام. مع السلامة!");
                    break;

                default:
                    System.out.println("✗ اختيار غير صحيح! حاول مرة أخرى.");
            }

        } while(choice != 4);

        scanner.close();
    }
}