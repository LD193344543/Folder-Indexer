package Indkstr;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        for(;;){

            System.out.print("\nВведите путь: ");

            String stringPath = sc.nextLine();

            Methods path = new Methods(stringPath);

            System.out.println("\n1) Скан директории; \n2) Найти дубликаты в директории; \n3) Проверить резервную копию с оригиналом; \n4) Выход; \n");

            System.out.print("Выберите номер действия: ");

            int d = sc.nextInt();
            sc.nextLine();

            if(d == 4){

                break;

            }
            else if(d == 1){

                path.scanDirectory();


            }
            else if(d == 2){

                path.findDuplicates();

            }
            else if(d == 3){

                System.out.println();
                System.out.print("Введите путь резервной копии: ");

                String Backup = sc.nextLine();
                path.verifyBackup(Path.of(Backup));

            }
            else{

                System.out.println("\nТакого действия нет, попробуйте еще раз.");
                continue;

            }

        }

    }

}