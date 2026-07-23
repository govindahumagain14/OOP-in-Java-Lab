//Q2) Java Program To Read Data From a File. - Using FileReader Class
//import java.io.*;
import java.io.FileReader;
import java.io.IOException; 

public class FileReaderEx {
    
    public static void main(String[] args) {
        
        char[] data = new char[100];

        try {

            FileReader fr = new FileReader("hello.txt");

            fr.read(data);
            
            System.out.println("Data in the file: ");
            System.out.println(data);

            fr.close();
        }

        // Exception Thrown
        catch (IOException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
    }
}
