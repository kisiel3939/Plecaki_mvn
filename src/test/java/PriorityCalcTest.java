import org.example.PriorityCalc;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


import java.util.List;


public class PriorityCalcTest {


   @Test
   public void testPrzykladowychDanych() {
      List<String> example = List.of(
            "vJrwpWtwJgWrhcsFMMfFFhFp",
            "jqHRNqRjqzjGDLGLrsFMfFZSrLrFZsSL",
            "PmmdzqPrVvPwwTWBwg",
            "wMqvLMZHhHMvwLHjbvcjnnSBnvTQFn",
            "ttgJtRGJQctTZtZT",
            "CrZsJsPPZsGzwwsLwLmpwMDw"
      );


      Assertions.assertEquals(157, PriorityCalc.sumaPriorytetów(example));
   }
}