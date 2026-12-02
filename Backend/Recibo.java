package Backend;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Recibo {
     private   boolean appendMove = true;
     private   File file = new File("Ticket.txt");

    public void leer(File file){
        try(FileReader file0 = new FileReader(file);
            BufferedReader reader = new BufferedReader(file0)){
                String line;
                System.out.println("*** Imprimiendo ticket ***");
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);   
                }

            } catch (IOException e){
                e.printStackTrace();
            }
        }


    
        
public void escribir(String datos){
        try (FileWriter fw = new FileWriter(file, appendMove);
                BufferedWriter write = new BufferedWriter(fw)) {
                write.write(datos);
                write.newLine();
                write.write("----------------------------------------");
                write.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
}
}
