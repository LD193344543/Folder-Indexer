package Indkstr;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;


public class Methods{

    Path path;


    public Methods(String stringPath){

        path = Paths.get(stringPath);


    }

    public void scanDirectory() throws IOException {

        System.out.println();

        System.out.println("Сканирование директории: " + path + "\n");

        try (Stream<Path> walk = Files.walk(path)) {

            walk.forEach(paths -> {

                long size = 0;

                try {

                    size = Files.isDirectory(paths) ? 0 : Files.size(paths);
                }

                catch (IOException e) {

                    throw new RuntimeException(e);

                }

                System.out.printf(" %s — Размер: %d байт%n", paths.toAbsolutePath(), size);


            });

        }

    }

    public void findDuplicates() throws IOException {

        System.out.println();

        System.out.println("Поиск дубликатов в: " + path + "\n");

        java.util.List<Path> allFiles;
        try (Stream<Path> walk = Files.walk(path)) {

            allFiles = walk.filter(Files::isRegularFile).toList();

        }

        for (int i = 0; i < allFiles.size(); i++) {

            Path file1 = allFiles.get(i);

            for (int j = i + 1; j < allFiles.size(); j++) {

                Path file2 = allFiles.get(j);

                try {

                    if (Files.size(file1) != Files.size(file2)) {

                        continue;

                    }

                    long mismatchIndex = Files.mismatch(file1, file2);

                    if (mismatchIndex == -1) {

                        System.out.println("Дубликаты: \n");
                        System.out.println(file1.toAbsolutePath());
                        System.out.println(file2.toAbsolutePath() + "\n");

                    }

                }

                catch (IOException e) {

                    throw new RuntimeException(e);

                }

            }

        }

    }

    public void verifyBackup(Path backup) throws IOException {

        System.out.println("\nПроверка резервной копии: ");
        System.out.println("\nОригинал: " + path);
        System.out.println("\nКопия: " + backup + "\n");

        try (Stream<Path> walk = Files.walk(path)) {

            walk.filter(Files::isRegularFile).forEach(origFile -> {

                Path relativePath = path.relativize(origFile);
                Path backupFile = backup.resolve(relativePath);

                if (!Files.exists(backupFile)) {

                    System.out.println("Файл отсутствует в копии: " + relativePath);

                }
                else {

                    try {

                        long origSize = Files.size(origFile);
                        long backupSize = Files.size(backupFile);

                        if (origSize != backupSize) {

                            System.out.println("Размер не совпадает для: " + relativePath);

                        }

                        else {

                            System.out.println("Проверен: " + relativePath);

                        }

                    }
                    catch (IOException e) {

                        throw new RuntimeException(e);

                    }

                }

            });

        }

    }

}