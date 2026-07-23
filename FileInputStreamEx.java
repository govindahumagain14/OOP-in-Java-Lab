//Lab 12 - Q2) Java Program To Read Data From a File. - Using FileInputStream Class
//import java.io.*;
import java.io.FileInputStream;
import java.io.IOException;

public class FileInputStreamEx {
    public static void main(String[] args) {

        try {

            FileInputStream fis = new FileInputStream("output.txt");

            System.out.println("Data in the file: ");

            int ch;
            while ((ch = fis.read()) != -1) {
                System.out.print((char)ch);
            }
            
            fis.close();
        }
        catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
