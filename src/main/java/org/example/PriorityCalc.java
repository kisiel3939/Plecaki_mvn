package org.example;


import java.util.List;


public class PriorityCalc {


   public static int sumaPriorytetów(List<String> linie) {
      return linie.stream()
            .map(Plecak::new)
            .mapToInt(p -> Plecak.priorytet(p.zleSpakowanyElement()))
            .sum();
   }
}