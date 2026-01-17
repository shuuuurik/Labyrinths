package academy.utils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Утилита для записи вывода в файл или в консоль. */
public class OutputWriter {

    private OutputWriter() {}

    /**
     * Записывает контент в файл или выводит в консоль.
     *
     * @param content строка, которую нужно записать
     * @param outputPath путь к файлу для записи (если null, выводится в консоль)
     * @return код возврата (0 — успех, 1 — ошибка)
     */
    public static int write(String content, String outputPath) {
        if (outputPath == null) {
            System.out.print(content);
            return 0;
        }
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(outputPath), StandardCharsets.UTF_8)) {
            writer.write(content);
            return 0;
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
            return 1;
        }
    }
}
