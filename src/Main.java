public class Main {
    public static void main(String[] args) {
        Picture picture = new Picture("Леонардо да Винчи", 100000, 1515, "Италия");
        picture.newFile();
        picture.saveToFile();
    }
}