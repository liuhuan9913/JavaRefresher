import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

    public class StudentManager {

        // --- 1. 定义数据结构 ---
        // 使用 static 集合模拟数据库（缓存），程序关闭后数据即消失
        // Map<学生ID, 学生对象>
        private static Map<Integer, Student> studentMap = new HashMap<>();
        private static Scanner scanner = new Scanner(System.in);

        // --- 2. 内部类：定义学生对象 (POJO) ---
        static class Student {
            private int id;
            private String name;
            private int age;

            public Student(int id, String name, int age) {
                this.id = id;
                this.name = name;
                this.age = age;
            }

            // Getter 和 Setter 方法
            public int getId() { return id; }
            public String getName() { return name; }
            public void setName(String name) { this.name = name; }
            public int getAge() { return age; }
            public void setAge(int age) { this.age = age; }

            @Override
            public String toString() {
                return "ID: " + id + ", 姓名: " + name + ", 年龄: " + age;
            }
        }

        // --- 3. 主程序入口 ---
        public static void main(String[] args) {
            // 预存一个数据方便测试
            studentMap.put(1, new Student(1, "张三", 20));

            while (true) {
                System.out.println("\n=== 学生信息管理系统 (内存版) ===");
                System.out.println("1. 查看所有学生");
                System.out.println("2. 添加学生");
                System.out.println("3. 修改学生");
                System.out.println("4. 删除学生");
                System.out.println("0. 退出系统");
                System.out.print("请输入操作编号: ");

                int choice = -1;
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("输入无效，请输入数字！");
                    continue;
                }

                switch (choice) {
                    case 1: listStudents(); break;
                    case 2: addStudent(); break;
                    case 3: updateStudent(); break;
                    case 4: deleteStudent(); break;
                    case 0:
                        System.out.println("系统已退出，数据已清空。");
                        System.exit(0);
                    default:
                        System.out.println("无效的选择，请重试。");
                }
            }
        }

        // --- 4. 功能实现方法 ---

        // [查] 查看所有
        private static void listStudents() {
            if (studentMap.isEmpty()) {
                System.out.println("-> 暂无学生数据。");
            } else {
                System.out.println("-> 学生列表:");
                // 遍历 Map 的值
                for (Student s : studentMap.values()) {
                    System.out.println(s);
                }
            }
        }

        // [增] 添加学生
        private static void addStudent() {
            System.out.print("请输入学生ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            if (studentMap.containsKey(id)) {
                System.out.println("错误：ID " + id + " 已存在！");
                return;
            }

            System.out.print("请输入姓名: ");
            String name = scanner.nextLine();
            System.out.print("请输入年龄: ");
            int age = Integer.parseInt(scanner.nextLine());

            Student newStudent = new Student(id, name, age);
            studentMap.put(id, newStudent);
            System.out.println("-> 添加成功！");
        }

        // [改] 修改学生
        private static void updateStudent() {
            System.out.print("请输入要修改的学生ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            Student student = studentMap.get(id);
            if (student == null) {
                System.out.println("错误：找不到ID为 " + id + " 的学生。");
                return;
            }

            System.out.println("当前信息: " + student);
            System.out.print("请输入新姓名 (回车跳过): ");
            String newName = scanner.nextLine();
            if (!newName.isEmpty()) {
                student.setName(newName);
            }

            System.out.print("请输入新年龄 (输入0跳过): ");
            try {
                String ageStr = scanner.nextLine();
                int newAge = ageStr.isEmpty() ? 0 : Integer.parseInt(ageStr);
                if (newAge != 0) {
                    student.setAge(newAge);
                }
            } catch (NumberFormatException e) {
                System.out.println("年龄输入错误，未修改年龄。");
            }

            System.out.println("-> 修改成功！");
        }

        // [删] 删除学生
        private static void deleteStudent() {
            System.out.print("请输入要删除的学生ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            if (studentMap.remove(id) != null) {
                System.out.println("-> 删除成功！");
            } else {
                System.out.println("错误：找不到ID为 " + id + " 的学生。");
            }
        }
    }

