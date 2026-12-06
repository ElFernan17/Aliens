package TestAlienJUnit;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import Aliens.Aliens;

public class TestAliensJUnit {
	
	Aliens a1 = new Aliens(32, "morado");
	
	
	@Test
	public void testsTamaño() {

		assertEquals(30, a1.getTamanio(), 0.0001);

	

	}
	
	@Test
	public void testAtributos() {
		
		assertEquals("morado", a1.getColor());
		
	}

	@Test
	public void testPrecios() {

		assertEquals(3, a1.getPrecioExtremidad(), 0.0001);

		assertEquals(6, a1.getPrecioCuerpo(), 0.0001);

		assertEquals(1.5, a1.getPrecioOjo(), 0.0001);

	}
	
	
	
	@Test
	public void testAgregarExtremidades() {

		assertTrue(a1.agregarBrazos(5));
		
		assertTrue(a1.agregarPiernas(5));
		
	}
	
	@Test
	public void testAgregarExtremidadesFallidas() {
		
		assertTrue(a1.agregarPiernas(11));
		
		assertTrue(a1.agregarBrazos(10));
		
		assertTrue(a1.agregarPiernas(2));
		
	}
	
	@Test 
	public void testCalcularPrecioTotal() {
		
		a1.agregarBrazos(5);
		
		a1.agregarPiernas(5);
		
		a1.agregarOjos(7);
		
		assertEquals(46.5, a1.getPrecioTotal());
		
	}

}
