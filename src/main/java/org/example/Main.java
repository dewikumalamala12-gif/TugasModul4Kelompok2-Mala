package org.example;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true) {
            System.out.println("\n=== TASPRO – Task Smart Prioritizer ===");
            System.out.println("1. Tambah Tugas");
            System.out.println("2. Lihat Semua Tugas");
            System.out.println("3. Tandai Selesai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> {
                    System.out.print("Nama tugas: ");
                    String name = sc.nextLine();
                    LocalDate deadline = null;
                    while (deadline == null) {
                        System.out.print("Deadline (yyyy-MM-dd): ");
                        deadline = DateUtils.parseDate(sc.nextLine());
                    }

                    System.out.print("Tingkat penting (1–5): ");
                    int importance = sc.nextInt();
                    System.out.print("Estimasi jam kerja: ");
                    int est = sc.nextInt();
                    sc.nextLine();

                    Task newTask = new Task(name, deadline, importance, est, false);
                    manager.addTask(newTask);
                    System.out.println("✅ Tugas berhasil ditambahkan!");
                }
                case 2 -> manager.displayTasks();
                case 3 -> {
                    manager.displayTasks();
                    System.out.print("Masukkan nomor tugas yang selesai: ");
                    int idx = sc.nextInt() - 1;
                    manager.markCompleted(idx);
                    System.out.println("Tugas ditandai selesai.");
                }
                case 4 -> {
                    System.out.println("Terima kasih telah menggunakan TASPRO.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }
}
