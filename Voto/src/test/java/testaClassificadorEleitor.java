import com.mackenzie.voto.classificadorEleitor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author filip
 */
public class testaClassificadorEleitor {
    classificadorEleitor classificador;
    
    public testaClassificadorEleitor() {
        classificador = new classificadorEleitor();
    }

    
    @Test
    public void testaIdadeInvalida(){
        System.out.println("Testa idade invalida");
        assertEquals("Idade Invalida", classificador.classificarEleitor(-5));
        assertEquals("Idade Invalida", classificador.classificarEleitor(145));
        assertEquals("Nao Permitido", classificador.classificarEleitor(0));
        assertEquals("Nao Permitido", classificador.classificarEleitor(1));
        assertEquals("Facultativo", classificador.classificarEleitor(130));
        
        //Valor limite
        assertEquals("Facultativo", classificador.classificarEleitor(129));
        assertEquals("Idade Invalida", classificador.classificarEleitor(131));
        
        assertEquals("Idade Invalida", classificador.classificarEleitor(-1));
        assertEquals("Nao Permitido", classificador.classificarEleitor(2));
     
    }
    
    @Test
    public void testaIdadeNaoPermitida(){
        assertEquals("Nao Permitido", classificador.classificarEleitor(0));
        assertEquals("Nao Permitido", classificador.classificarEleitor(14));
        assertEquals("Nao Permitido", classificador.classificarEleitor(15));
        
        assertEquals("Nao Permitido", classificador.classificarEleitor(10));
        assertEquals("Nao Permitido", classificador.classificarEleitor(7));
    }
    
    @Test
    public void testaIdadeFacultativo(){
        assertEquals("Facultativo", classificador.classificarEleitor(16));
        assertEquals("Facultativo", classificador.classificarEleitor(17));
        
        assertEquals("Obrigatorio", classificador.classificarEleitor(69));
        assertEquals("Facultativo", classificador.classificarEleitor(70));
        assertEquals("Facultativo", classificador.classificarEleitor(71));
        
        assertEquals("Facultativo", classificador.classificarEleitor(129));
        assertEquals("Facultativo", classificador.classificarEleitor(130));
        assertEquals("Idade Invalida", classificador.classificarEleitor(131));
        
        assertEquals("Facultativo", classificador.classificarEleitor(90));
        assertEquals("Facultativo", classificador.classificarEleitor(85));
    }

    @Test
    public void testaObrigatorio(){
       assertEquals("Facultativo", classificador.classificarEleitor(17));
       assertEquals("Obrigatorio", classificador.classificarEleitor(18));
       assertEquals("Obrigatorio", classificador.classificarEleitor(19));
       
       assertEquals("Obrigatorio", classificador.classificarEleitor(68));
       assertEquals("Obrigatorio", classificador.classificarEleitor(69));
       assertEquals("Facultativo", classificador.classificarEleitor(70));
       
       
    }

}


