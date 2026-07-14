import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingDemo {
    public static void main(String[] args) {
        String fileName = "student.txt";

        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write("Name: Rahul\n");
            writer.write("Course: Java Full Stack\n");
            writer.write("Marks: 92\n");
            writer.close();
            System.out.println("Data written successfully.");
        } catch (IOException e) {
            System.out.println("Write Error: " + e.getMessage());
        }

        try {
            FileReader reader = new FileReader(fileName);
            int ch;
            System.out.println("\nFile Contents:");
            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Read Error: " + e.getMessage());
        }
    }
}
