package org.example;


import java.util.HashSet;
import java.util.Set;


public class Plecak {
   private final String z;


   public Plecak(String z) {
      this.z = z;
   }


   public String zawartoscKomory1() {
      return z.substring(0, z.length() / 2);
   }


   public String zawartoscKomory2() {
      return z.substring(z.length() / 2);
   }


   public char zleSpakowanyElement() {
      String left = zawartoscKomory1();
      String right = zawartoscKomory2();


      Set<Character> set = new HashSet<>();
      for (char c : left.toCharArray()) set.add(c);


      for (char c : right.toCharArray()) {
         if (set.contains(c)) return c;
      }
      return ' ';
   }


   public static int priorytet(char c) {
      if (c >= 'a' && c <= 'z') return c - 'a' + 1;
      if (c >= 'A' && c <= 'Z') return c - 'A' + 27;
      throw new IllegalArgumentException("Niepoprawny znak: " + c);
   }
}