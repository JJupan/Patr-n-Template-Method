package service;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class MageAttackActionTest {

    private MageAttackAction action;
    private ByteArrayOutputStream out;

    @Before
    public void setUp() {
        action = new MageAttackAction("Merlin", 20);
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @Test
    public void TestToString() {
        String esperado = "MageAttackAction{attacker=Merlin, baseDamage=20}";
        String obtenido = action.toString();
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestPrepare() {
        action.prepare();
        String obtenido = out.toString().trim();
        String esperado = "el mago canaliza energía mágica";
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestCalculateDamage() {
        int esperado = 30; 
        int obtenido = action.calculateDamage();
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestExecute() {
        action.execute();
        String obtenido = out.toString().trim();
        String esperado = "MageAttackAction: hechizo lanzado";
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestPerformAttack() {
        action.performAttack();
        String obtenido = out.toString().trim();

        assertTrue(obtenido.contains("el mago canaliza energía mágica"));
        assertTrue(obtenido.contains("Daño calculado: 30"));
        assertTrue(obtenido.contains("MageAttackAction: hechizo lanzado"));
    }
}
