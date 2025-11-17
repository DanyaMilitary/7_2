import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите ссылку на изображение: ");
        String url = scanner.nextLine();

        System.out.print("Введите названия для jpg файла: ");
        String name = scanner.nextLine();

        try {
            URL u = new URL(url);
            InputStream inputStream = u.openStream();
            Files.copy(inputStream, Paths.get(name + ".jpg"));
            inputStream.close();

            System.out.println("Файл скачен.");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}