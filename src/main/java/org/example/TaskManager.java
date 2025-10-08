package org.example;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.*;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private final String FILE_PATH = "tasks.json";
    private final Gson gson;

    public TaskManager() {
        gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new JsonSerializer<LocalDate>() {
                    public JsonElement serialize(LocalDate src, Type typeOfSrc, JsonSerializationContext context) {
                        return new JsonPrimitive(src.toString());
                    }
                })
                .registerTypeAdapter(LocalDate.class, new JsonDeserializer<LocalDate>() {
                    public LocalDate deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
                            throws JsonParseException {
                        return LocalDate.parse(json.getAsString());
                    }
                })
                .setPrettyPrinting()
                .create();

        loadTasks();
    }

    public void addTask(Task task) {
        tasks.add(task);
        saveTasks();
    }

    public void markCompleted(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).setCompleted(true);
            saveTasks();
        }
    }

    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Belum ada tugas.");
            return;
        }

        tasks.sort((a, b) -> Double.compare(b.calculatePriority(), a.calculatePriority()));

        System.out.println("\n=== Daftar Tugas Berdasarkan Prioritas ===");
        int completedCount = 0;
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            if (t.isCompleted()) completedCount++;

            System.out.printf(
                    "%d. [%s] %s (Deadline: %s, Importance: %d, Est: %dj, Priority: %.1f%%)%n",
                    i + 1,
                    t.isCompleted() ? "Selesai" : "Belum",
                    t.getName(),
                    t.getDeadline(),
                    t.getImportance(),
                    t.getEstHours(),
                    t.calculatePriority() * 100
            );
        }

        System.out.printf(
                "%nProgress: %d/%d tugas selesai (%.1f%%)%n",
                completedCount, tasks.size(), (completedCount * 100.0 / tasks.size())
        );
    }

    private void saveTasks() {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(tasks, writer);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    private void loadTasks() {
        File f = new File(FILE_PATH);
        if (!f.exists()) return;

        try (Reader reader = new FileReader(f)) {
            Type listType = new TypeToken<ArrayList<Task>>() {}.getType();
            tasks = gson.fromJson(reader, listType);
            if (tasks == null) tasks = new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        }
    }
}
