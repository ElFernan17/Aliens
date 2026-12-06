package TestAliens;

import Aliens.Aliens;

public class TestConstructores {

	public static void main(String[] args) {

		Aliens a1 = new Aliens(32, "morado");
		
		a1.agregarBrazos(5);
		
		a1.agregarPiernas(5);
		
		a1.agregarOjos(7);
		
		a1.imprimir();
		
		Aliens a2 = new Aliens(15, "rosa");
		
		a2.imprimir();

	}

}
