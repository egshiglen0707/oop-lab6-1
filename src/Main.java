import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String OUTPUT_FILE = "output.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Оролтын файлын нэр: ");
        String inputFileName = scanner.nextLine().trim();

        if (inputFileName.isEmpty()) {
            System.out.println("Алдаа: Файлын нэр хоосон байж болохгүй.");
            return;
        }

        BufferedReader reader = null;
        BufferedWriter writer = null;

        try {
            System.out.println("Файлаас уншиж байна: " + inputFileName);
            reader = new BufferedReader(new FileReader(inputFileName));
            writer = new BufferedWriter(new FileWriter(OUTPUT_FILE));

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(toPascalCase(line));
                writer.newLine();
            }

            System.out.println(OUTPUT_FILE + " файлд бичиж дууслаа.");
        } catch (FileNotFoundException e) {
            System.out.println("Алдаа: '" + inputFileName + "' файл олдсонгүй.");
        } catch (IOException e) {
            System.out.println("Алдаа: Файл унших эсвэл бичих үед асуудал гарлаа.");
        } finally {
            closeReader(reader);
            closeWriter(writer);
        }
    }

    public static String toPascalCase(String line) {
        StringBuilder result = new StringBuilder();
        String[] words = line.trim().split("\\s+");

        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }

            String lowerWord = word.toLowerCase();
            result.append(Character.toUpperCase(lowerWord.charAt(0)));

            if (lowerWord.length() > 1) {
                result.append(lowerWord.substring(1));
            }
        }

        return result.toString();
    }

    private static void closeReader(BufferedReader reader) {
        if (reader == null) {
            return;
        }

        try {
            reader.close();
        } catch (IOException e) {
            System.out.println("Анхааруулга: Оролтын файлыг хааж чадсангүй.");
        }
    }

    private static void closeWriter(BufferedWriter writer) {
        if (writer == null) {
            return;
        }

        try {
            writer.close();
        } catch (IOException e) {
            System.out.println("Анхааруулга: Гаралтын файлыг хааж чадсангүй.");
        }
    }
}
