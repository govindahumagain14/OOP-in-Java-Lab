//Lab 12 - Q1) Java Program To Write Data To a File. - Using FileWriter Class
//import java.io.*;
import java.io.FileWriter;
import java.io.IOException; 

public class FileWriterEx {
    
    public static void main(String[] args) {
           
        try {

            FileWriter fw = new FileWriter("hello.txt");

            // Writing To File
            fw.write("Hello Welcome To Java Lab!!");
            
            System.out.println("Data Successfully written to a file.");
            fw.close();
        }

        // Exception Thrown
        catch (IOException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
    }
}
