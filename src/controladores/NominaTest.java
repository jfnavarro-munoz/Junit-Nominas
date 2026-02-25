package controladores;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class NominaTest {

    Nomina nomina;

    //datos

    @Test
    void baseNegativa() {
        nomina = new Nomina();
        double resultado = nomina.calcularSalarioNeto(-1000, 2, 5);
        assertEquals(-1, resultado);
    }

    @Test
    void aniosNegativos() {
        nomina = new Nomina();
        double resultado = nomina.calcularSalarioNeto(1500, -1, 5);
        assertEquals(-1, resultado);
    }

    @Test
    void horasNegativas() {
        nomina = new Nomina();
        double resultado = nomina.calcularSalarioNeto(1500, 2, -3);
        assertEquals(-1, resultado);
    }

    // Hhoras extra

    @Test
    void horasExtraMayores() {
        nomina = new Nomina();
        double resultado = nomina.calcularSalarioNeto(1500, 0, 15);
        assertTrue(resultado > 0); 
    }

    @Test
    void horasExtraMenores() {
        nomina = new Nomina();
        double resultado = nomina.calcularSalarioNeto(1500, 0, 5);
        assertTrue(resultado > 0);
    }

    //irfp

    @Test
    void sueldoBrutoMenor() {
        nomina = new Nomina();
        double resultado = nomina.calcularSalarioNeto(1500, 0, 0);
        assertEquals(1350, resultado); 
    }

    @Test
    void sueldoBrutoMayorOIgual
    () {
        nomina = new Nomina();
        double resultado = nomina.calcularSalarioNeto(1900, 2, 0);
      
        assertEquals(1700, resultado);
    }
}