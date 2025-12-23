

import com.mycompany.calculatorproject.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    
    @Test
    void testAddition() {
        int result = (int) calculator.add(5, 4);
        assertEquals(9, result);
    }

   
    @Test
    void testSoustraction() {
        int result = (int) calculator.sub(5, 4);
        assertEquals(1, result);
    }

    
    @Test
    void testMultiplication() {
        int result = (int) calculator.mul(3, 8);
        assertEquals(24, result);
    }

  
    @Test
    void testDivision() {
        int result = (int) calculator.div(10, 4); // division entière
        assertEquals(2, result);
    }

    @Test
    void testDivisionParZero() {
        assertThrows(ArithmeticException.class, () -> calculator.div(5, 0));
    }
}
