import static org.junit.jupiter.api.Assertions.*;

import es.gimbernat.testingejercicis.Empleado;
import es.gimbernat.testingejercicis.Fichaje;
import org.junit.jupiter.api.Test;

public class EmpleadoHistorialTest {

    @Test
    public void testHistorialVacioAlCrearEmpleado() {
        Empleado e = new Empleado("Eloi");
        assertTrue(e.getHistorial().isEmpty());
    }

    @Test
    public void testHistorialTrasFichajeEntrada() {
        Empleado e = new Empleado("Eloi");
        e.ficharEntrada();
        assertEquals(1, e.getHistorial().size());
    }

    @Test
    public void testHistorialTrasEntradaYSalida() {
        Empleado e = new Empleado("Eloi");
        e.ficharEntrada();
        e.ficharSalida();
        assertEquals(2, e.getHistorial().size());
    }

    @Test
    public void testPrimerFichajeEsEntrada() {
        Empleado e = new Empleado("Eloi");
        e.ficharEntrada();
        assertEquals(Fichaje.Tipo.ENTRADA, e.getHistorial().get(0).getTipo());
    }

    @Test
    public void testPrimerFichajeEsSalida() {
        Empleado e = new Empleado("Eloi");
        e.ficharEntrada();
        e.ficharSalida();
        assertEquals(Fichaje.Tipo.SALIDA, e.getHistorial().get(1).getTipo());
    }

    @Test
    public void testNoAñadirFichajeIncorrecto() {
        Empleado e = new Empleado("Eloi");
        assertFalse(e.ficharSalida());
        assertTrue(e.getHistorial().isEmpty());
        e.ficharEntrada();
        assertEquals(1, e.getHistorial().size());
        assertFalse(e.ficharEntrada());
        assertEquals(1, e.getHistorial().size());
    }
}
