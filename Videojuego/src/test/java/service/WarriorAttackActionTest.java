package service;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class WarriorAttackActionTest {

    private WarriorAttackAction action;
    private ByteArrayOutputStream out;

    @Before
    public void setUp() {
        action = new WarriorAttackAction("Juan", 10);
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @Test
    public void TestToString() {
        String esperado = "WarriorAttackAction{attacker=Juan, baseDamage=10}";
        String obtenido = action.toString();
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestPrepare() {
        action.prepare();
        String obtenido = out.toString().trim();
        String esperado = "el guerrero se prepara para atacar";
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestCalculateDamage() {
        int esperado = 15;
        int obtenido = action.calculateDamage();
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestExecute() {
        action.execute();
        String obtenido = out.toString().trim();
        String esperado = "WarriorAttackAction: golpe físico.";
        assertEquals(esperado, obtenido);
    }

    @Test
    public void TestPerformAttack() {
        action.performAttack();
        String obtenido = out.toString().trim();


        assertTrue(obtenido.contains("el guerrero se prepara para atacar"));
        assertTrue(obtenido.contains("Daño calculado: 15"));
        assertTrue(obtenido.contains("WarriorAttackAction: golpe físico."));
    }
}
