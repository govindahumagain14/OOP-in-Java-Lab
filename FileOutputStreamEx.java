//Lab 12 - Q1) Java Program To Write Data To a File. - Using FileOutputStream Class
//import java.io.*;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamEx {
    public static void main(String[] args) {
        
        String data = "Hello, World!";

        try {

            FileOutputStream fos = new FileOutputStream("output.txt");     
            // Convert the string into bytes
            byte[] dataBytes = data.getBytes();

            // Write the bytes to the file
            fos.write(dataBytes);

            System.out.println("Data successfully written to the file.");
            fos.close();
        }
        catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
