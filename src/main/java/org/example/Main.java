package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true) {
            System.out.println("タスク管理アプリ");
            System.out.println("1. タスク追加");
            System.out.println("2. タスク一覧");
            System.out.println("3. タスク更新");
            System.out.println("4. タスク完了");
            System.out.println("5. タスク削除");
            System.out.println("6. 終了");
            System.out.println(" 数字を入力してください ");

            if (!scanner.hasNextInt()) {
                System.out.println("入力に誤りがあります");
                scanner.nextLine();
                continue;
            }
            int menu = scanner.nextInt();
            scanner.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("タスク名を入力してください: ");
                    String taskName = scanner.nextLine();
                    manager.addTask(taskName);
                    break;
                case 2:
                    manager.showTasks();
                    break;
                case 3:
                    System.out.print("更新するIDを入力してください: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("新しいタスク名を入力してください: ");
                    String newTitle = scanner.nextLine();
                    manager.updateTask(updateId, newTitle);
                    break;
                case 4:
                    System.out.print("完了にするIDを入力してください: ");
                    int completeId = scanner.nextInt();
                    scanner.nextLine();
                    manager.completeTask(completeId);
                    break;
                case 5:
                    System.out.print("削除するIDを入力してください: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    manager.deleteTask(deleteId);
                    break;
                case 6:
                    System.out.println("終了します");
                    return;
                default:
                    System.out.println("1〜6を入力してください");
            }
        }
    }
}




