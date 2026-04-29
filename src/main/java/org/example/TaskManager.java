package org.example;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String title) {
        if (title == null || title.isBlank()) {
            System.out.println("タスク名は空にできません");
            return;
        }

        Task task = new Task(nextId, title);
        tasks.add(task);
        nextId++;
        System.out.println("タスクを追加しました");
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("タスクありません");
            return;
        }

        for (Task s : tasks) {
            System.out.println("ID: " + s.getId() + " / タイトル: " + s.getTitle() + " / 状態: " + s.getStatus());
        }
    }

    public void deleteTask(int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.remove(i);
                System.out.println("削除しました");
                return;
            }
        }
        System.out.println("該当タスクが見つかりません");
    }

    public void completeTask(int id) {
        for (Task s : tasks) {
            if (s.getId() == id) {
                s.setCompleted(true);
                System.out.println("完了しました");
                return;
            }
        }
        System.out.println("該当タスクが見つかりません");
    }

    public void updateTask(int id, String newTitle) {
        if (newTitle == null || newTitle.isBlank()) {
            System.out.println("タスク名は空にできません");
            return;
        }

        for (Task s : tasks) {
            if (s.getId() == id) {
                s.setTitle(newTitle);
                System.out.println("更新しました");
                return;
            }
        }
        System.out.println("該当タスクが見つかりません");
    }
}