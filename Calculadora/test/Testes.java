/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 
@Filipe Franchini Ferreira Fontes

*/



import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**1
 *
 *
 */
public class Testes {
    
    public Testes() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        Object calc;
        calc = new Calculadora();
    }
    
    @AfterEach
    public void tearDown() {
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
    
    @Test
    public void testaSoma(){
        Calculadora calc = new Calculadora();
        assertEquals(calc.somar(2,2), 4);
        assertEquals(calc.somar(-2,-2), -4);
        assertEquals(calc.somar(2, -2), 0);
        assertFalse(calc.somar(2, -2) ==1);
    }
    
    @Test
    public void testaSubtrai(){
        Calculadora calc = new Calculadora();
        assertEquals(calc.subtrair(2,2), 0);
    }
    
    @Test
    public void testaMultiplica(){
        Calculadora calc = new Calculadora();
        assertEquals(calc.multiplicar(2, 2), 4);
        assertEquals(calc.multiplicar(-5, -10), 50);
        
    }
    
    @Test
    public void testaDivisao(){
        Calculadora calc = new Calculadora();
        Exception exception = assertThrows(
			ArithmeticException.class, 
			() -> calc.divisao(1, 0));
        
        assertEquals(calc.divisao(2,2), 1);
        assertEquals(calc.divisao(2,0), 1);
        
    }
    
}
