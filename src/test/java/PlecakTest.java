import org.example.Plecak;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class PlecakTest {


   @Test
   public void zwrociZawartoscKomory1a() {
      String z = "vJrwpWtwJgWrhcsFMMfFFhFp";
      Plecak plecak = new Plecak(z);
      Assertions.assertEquals("vJrwpWtwJgWr", plecak.zawartoscKomory1());
   }


   @Test
   public void zwrociZawartoscKomory2b() {
      String z = "vJrwpWtwJgWrhcsFMMfFFhFp";
      Plecak plecak = new Plecak(z);
      Assertions.assertEquals("hcsFMMfFFhFp", plecak.zawartoscKomory2());
   }


   @Test
   public void zwrociZleSpakowanyElement1() {
      String z = "vJrwpWtwJgWrhcsFMMfFFhFp";
      Plecak plecak = new Plecak(z);
      Assertions.assertEquals('p', plecak.zleSpakowanyElement());
   }


   @Test
   public void testPriorytetu() {
      Assertions.assertEquals(16, Plecak.priorytet('p'));
      Assertions.assertEquals(38, Plecak.priorytet('L'));
   }
}