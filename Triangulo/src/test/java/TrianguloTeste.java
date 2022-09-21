import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.mackenzie.triangulo.Triangulo;

/**
 *
 * @author Filipe Franchini Ferreira Fontes
 */
public class TrianguloTeste {
        Triangulo triangulo1 = new Triangulo(200,10,1); //N é triangulo
        Triangulo triangulo2 = new Triangulo(3,3,3); //É EQUILATERO
        Triangulo triangulo3 = new Triangulo(10,10,12);// È ISOSELES
        Triangulo triangulo4 = new Triangulo(5,7,8); //É ESCALENO
    
    public TrianguloTeste() {
    }
    
    @BeforeAll
    public void setUp() {
    }
    
    @Test
    public void testaEhTriangulo(){
        assertFalse(triangulo1.ehTriangulo());
        assertEquals(triangulo2.ehTriangulo(), true);
        assertEquals(triangulo3.ehTriangulo(), true);
        assertEquals(triangulo4.ehTriangulo(), true);
    }
    
    @Test
    public void testaEhEquilatero(){
        assertEquals(triangulo1.ehEquilatero(), false);
        assertEquals(triangulo2.ehEquilatero(), true);
        assertEquals(triangulo3.ehEquilatero(), false);
        assertEquals(triangulo4.ehEquilatero(), false);
    }
    
    @Test
    public void testaEhIsoseles(){
        assertEquals(triangulo1.ehIsoseles(), false);
        assertEquals(triangulo2.ehIsoseles(), false);
        assertEquals(triangulo3.ehIsoseles(), true);
        assertEquals(triangulo4.ehIsoseles(), false);
    }
    
    @Test
    public void testaEhEscaleno(){
        assertEquals(triangulo1.ehEscaleno(), false);
        assertEquals(triangulo2.ehEscaleno(), false);
        assertEquals(triangulo3.ehEscaleno(), false);
        assertEquals(triangulo4.ehEscaleno(), true);    
    }
}