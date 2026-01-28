package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import matrices.Matriz;
import matrices.DimensionesIncompatibles;

public class MatrizTest {

    // 1. Test Exception for Incompatible Dimensions
    @Test
    public void testMultiplicarExcepcion() {
        Matriz a = new Matriz(2, 2, false);
        Matriz b = new Matriz(3, 3, false); // Different size
        
        assertThrows(DimensionesIncompatibles.class, () -> {
            a.multiplicar(b);
        });
    }

    // 2. Test Basic Multiplication (3x3)
    @Test
    public void testMultiplicarBasico() throws DimensionesIncompatibles {
        // Identity Matrix (Diagonal 1s)
        Matriz identity = new Matriz(3, 3, false);
        for(int i=0; i<3; i++) identity.setCelda(i, i, 1);

        // Random Matrix
        Matriz b = new Matriz(3, 3, true);
        
        // Anything * Identity = Itself
        Matriz result = identity.multiplicar(b);
        assertTrue(result.esIgual(b));
    }

    // 3. Test Transpose (3x3)
    @Test
    public void testTranspuestaBasica() {
        Matriz m = new Matriz(3, 3, false);
        m.setCelda(0, 2, 50); // Row 0, Col 2
        
        Matriz t = m.transpuesta();
        assertEquals(50, t.getCelda(2, 0)); // Should be Row 2, Col 0
    }

    // 4. Compound Operations
    @Test
    public void testOperacionesCompuestas() throws DimensionesIncompatibles {
        Matriz z = new Matriz(3, 3, true);
        Matriz q = new Matriz(3, 3, true);

        // Check (Z^T)^T = Z
        assertTrue(z.transpuesta().transpuesta().esIgual(z));

        // Check (Z * Q)^T = Q^T * Z^T
        Matriz left = z.multiplicar(q).transpuesta();
        Matriz right = q.transpuesta().multiplicar(z.transpuesta());
        
        assertTrue(left.esIgual(right));
    }
}