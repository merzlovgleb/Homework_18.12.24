import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;

public class Picture {
private String authorName;
private int pictureCost;
private int createYear;
private String createCountry;

    public Picture(String authorName, int pictureCost, int createYear, String createCountry) {
        this.authorName = authorName;
        this.pictureCost = pictureCost;
        this.createYear = createYear;
        this.createCountry = createCountry;

    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public int getPictureCost() {
        return pictureCost;
    }

    public void setPictureCost(int pictureCost) {
        this.pictureCost = pictureCost;
    }

    public int getCreateYear() {
        return createYear;
    }

    public void setCreateYear(int createYear) {
        this.createYear = createYear;
    }

    public String getCreateCountry() {
        return createCountry;
    }

    public void setCreateCountry(String createCountry) {
        this.createCountry = createCountry;
    }

    public void newFile () {
        Path path = Paths.get("file.txt");
        try {
            if (!Files.exists(path)) {
                Files.createFile(path);
                System.out.println("Файл создан успешно");
            } else
                System.out.println("Этот файл уже существует");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void saveToFile() {
        Path path = Paths.get("file.txt");
        List<String> lines = Arrays.asList(authorName, Integer.toString(pictureCost), Integer.toString(createYear), createCountry);
        try {
            Files.write(path, lines, StandardOpenOption.WRITE);
            System.out.println("Данные добавлены в файл");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   public void loadFromFile() {
        Path path = Paths.get("file.txt");
        try {
            List<String> lines = Files.readAllLines(path);
            System.out.println("Содержимое файла:");
            for (String line : lines) {
                System.out.println(line);
            }
            this.authorName = lines.get(0);
            this.pictureCost = Integer.parseInt(lines.get(1));
            this.createYear = Integer.parseInt(lines.get(2));
            this.createCountry = lines.get(3);
            System.out.println("измененные данные из файла: ");
            System.out.println(authorName);
            System.out.println(pictureCost);
            System.out.println(createYear);
            System.out.println(createCountry);

        } catch (IOException e) {
            System.err.println("Не удалось прочитать файл: " + e.getMessage());
        }

   }
}