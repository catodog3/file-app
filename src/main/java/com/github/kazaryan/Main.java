package com.github.kazaryan;

import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        FileDto cfg = FileDto.builder()
                .baseDir(Path.of("demo"))
                .extension("txt")
                .build();

        Path dir = cfg.getBaseDir();
        Path a = dir.resolve("a." + cfg.getExtension());
        Path b = dir.resolve("b." + cfg.getExtension());
        Path copy = dir.resolve("a-copy." + cfg.getExtension());

        // запись
        FileUtils.writeTextFile(a, "Hello");
        FileUtils.writeTextFile(b, "World");

        // чтение
        String text = FileUtils.readTextFile(a);
        System.out.println("Read a.txt: " + text);

        // копирование
        FileUtils.copyFile(a, copy, true);
        System.out.println("Copied to: " + copy);

        // поиск по расширению
        List<Path> found = FileUtils.findFilesByExtension(dir, cfg.getExtension());
        System.out.println("Found files: ");
        found.forEach(p -> System.out.println(" - " + p));

        // удаление
        FileUtils.deleteFile(copy);
        System.out.println("Deleted: " + copy);
    }
}