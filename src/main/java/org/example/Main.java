package org.example;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class Main {
   public static void main(String[] args) throws IOException {
      if (args.length == 0) {
         System.out.println("Użycie: java -jar app.jar <plik>");
         return;
      }


      Path p = Path.of(args[0]);
      List<String> linie = Files.readAllLines(p);


      int wynik = PriorityCalc.sumaPriorytetów(linie);
      System.out.println("Suma priorytetów: " + wynik);
   } 
}