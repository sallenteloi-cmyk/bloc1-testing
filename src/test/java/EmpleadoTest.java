import static org.junit.jupiter.api.Assertions.*;

import es.gimbernat.testingejercicis.Empleado;
import es.gimbernat.testingejercicis.Fichaje;
import org.junit.jupiter.api.Test;

public class EmpleadoTest {


    @Test
    public void testCrearEmpleadoNombreValido() {
        Empleado e = new Empleado("Eloi");
        assertEquals("Eloi", e.getNombre());
        assertFalse(e.isDentroEmpresa());
        assertTrue(e.getHistorial().isEmpty());
    }


    @Test
    public void testCrearEmpleadoNombreVacio() {
        Empleado e = new Empleado("");
        assertEquals("Sin nombre", e.getNombre());
    }


    @Test
    public void testCrearEmpleadoNombreNull() {
        Empleado e = new Empleado(null);
        assertEquals("Sin nombre", e.getNombre());
    }


    @Test
    public void testFichajeEntradaCorrecto() {
        Empleado e = new Empleado("Eloi");
        assertTrue(e.ficharEntrada());
        assertTrue(e.isDentroEmpresa());
        assertEquals(1, e.getHistorial().size());
        assertEquals(Fichaje.Tipo.ENTRADA, e.getHistorial().get(0).getTipo());
    }


    @Test
    public void testFichajeEntradaDoble() {
        Empleado e = new Empleado("Eloi");
        assertTrue(e.ficharEntrada());
        assertFalse(e.ficharEntrada());
    }


    @Test
    public void testFichajeSalidaCorrecto() {
        Empleado e = new Empleado("Eloi");
        e.ficharEntrada();
        assertTrue(e.ficharSalida());
        assertFalse(e.isDentroEmpresa());
        assertEquals(2, e.getHistorial().size());
        assertEquals(Fichaje.Tipo.SALIDA, e.getHistorial().get(1).getTipo());
    }


    @Test
    public void testFichajeSalidaDoble() {
        Empleado e = new Empleado("Eloi");
        assertFalse(e.ficharSalida());
        e.ficharEntrada();
        e.ficharSalida();
        assertFalse(e.ficharSalida());
    }


    @Test
    public void testCambioEstadoDentroFuera() {
        Empleado e = new Empleado("Eloi");

        assertFalse(e.isDentroEmpresa());

        e.ficharEntrada();
        assertTrue(e.isDentroEmpresa());

        e.ficharSalida();
        assertFalse(e.isDentroEmpresa());
    }
}
