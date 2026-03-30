package week7;

import java.io.*;

public class ReadResults {
    public static void main(String[] args) {

        try {
            DataInputStream dis = new DataInputStream(
                new FileInputStream("results.dat"));

            System.out.println("Student Records:\n");

            while (true) {
                try {
                    String name = dis.readUTF();
                    String regNo = dis.readUTF();
                    double marks = dis.readDouble();

                    System.out.println("Name: " + name);
                    System.out.println("Reg No: " + regNo);
                    System.out.println("Marks: " + marks);
                    System.out.println("----------------------");

                } catch (EOFException e) {
                    break; // End of file reached
                }
            }

            dis.close();

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}