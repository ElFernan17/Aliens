package TestAlienJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

import Aliens.Aliens;

public class TestAliensJUnitAI {

	// Tolerancia para comparar valores double
	private static final double DELTA = 0.0001;

	// ===================== ASIGNACIÓN DE ATRIBUTOS =====================

	// Valida que un tamaño dentro del rango se asigna tal cual
	@Test
	public void crearAlien_tamanioValido_asignaTamanio() {
		Aliens alien = new Aliens(10, "Verde");

		assertEquals(10, alien.getTamanio());
	}

	// Valida que el color se asigna correctamente
	@Test
	public void crearAlien_asignaColor() {
		Aliens alien = new Aliens(10, "Verde");

		assertEquals("Verde", alien.getColor());
	}

	// Valida que el número de ojos inicia en 0
	@Test
	public void crearAlien_numeroOjosInicialEsCero() {
		Aliens alien = new Aliens(10, "Verde");

		assertEquals(0, alien.getNumeroOjos());
	}

	// Valida que el número de brazos inicia en 0
	@Test
	public void crearAlien_numeroBrazosInicialEsCero() {
		Aliens alien = new Aliens(10, "Verde");

		assertEquals(0, alien.getNumeroBrazos());
	}

	// Valida que el número de pies inicia en 0
	@Test
	public void crearAlien_numeroPiesInicialEsCero() {
		Aliens alien = new Aliens(10, "Verde");

		assertEquals(0, alien.getNumeroPies());
	}

	// Valida que cada alien conserva sus propios datos (objetos independientes)
	@Test
	public void crearDosAliens_cadaUnoConservaSusDatos() {
		Aliens a1 = new Aliens(8, "Azul");
		Aliens a2 = new Aliens(25, "Rojo");

		assertEquals(8, a1.getTamanio());
		assertEquals("Azul", a1.getColor());
		assertEquals(25, a2.getTamanio());
		assertEquals("Rojo", a2.getColor());
	}

	// ===================== RESTRICCIONES DEL TAMAÑO =====================

	// Tamaño menor al mínimo: se ajusta a 5
	@Test
	public void crearAlien_tamanioMenorAlMinimo_seAjustaACinco() {
		Aliens alien = new Aliens(3, "Verde");

		assertEquals(5, alien.getTamanio());
	}

	// Tamaño justo debajo del mínimo (4): se ajusta a 5
	@Test
	public void crearAlien_tamanioCuatro_seAjustaACinco() {
		Aliens alien = new Aliens(4, "Verde");

		assertEquals(5, alien.getTamanio());
	}

	// Tamaño exactamente en el mínimo (5): se mantiene
	@Test
	public void crearAlien_tamanioIgualAlMinimo_seMantiene() {
		Aliens alien = new Aliens(5, "Verde");

		assertEquals(5, alien.getTamanio());
	}

	// Tamaño exactamente en el máximo (30): se mantiene
	@Test
	public void crearAlien_tamanioIgualAlMaximo_seMantiene() {
		Aliens alien = new Aliens(30, "Verde");

		assertEquals(30, alien.getTamanio());
	}

	// Tamaño justo encima del máximo (31): se ajusta a 30
	@Test
	public void crearAlien_tamanioTreintaYUno_seAjustaATreinta() {
		Aliens alien = new Aliens(31, "Verde");

		assertEquals(30, alien.getTamanio());
	}

	// Tamaño muy mayor al máximo: se ajusta a 30
	@Test
	public void crearAlien_tamanioMayorAlMaximo_seAjustaATreinta() {
		Aliens alien = new Aliens(100, "Verde");

		assertEquals(30, alien.getTamanio());
	}

	// Tamaño cero: se ajusta al mínimo (5)
	@Test
	public void crearAlien_tamanioCero_seAjustaACinco() {
		Aliens alien = new Aliens(0, "Verde");

		assertEquals(5, alien.getTamanio());
	}

	// Tamaño negativo: se ajusta al mínimo (5)
	@Test
	public void crearAlien_tamanioNegativo_seAjustaACinco() {
		Aliens alien = new Aliens(-10, "Verde");

		assertEquals(5, alien.getTamanio());
	}

	// Tamaño intermedio del rango: se mantiene
	@Test
	public void crearAlien_tamanioIntermedio_seMantiene() {
		Aliens alien = new Aliens(17, "Verde");

		assertEquals(17, alien.getTamanio());
	}

	// ===================== CÁLCULO DE PRECIOS =====================

	// Precio del cuerpo = tamaño * 0.20
	@Test
	public void crearAlien_precioCuerpoEsTamanioPorDosDecimas() {
		Aliens alien = new Aliens(10, "Verde");

		// 10 * 0.20 = 2.0
		assertEquals(2.0, alien.getPrecioCuerpo(), DELTA);
	}

	// Precio de la extremidad = tamaño * 0.10
	@Test
	public void crearAlien_precioExtremidadEsTamanioPorUnaDecima() {
		Aliens alien = new Aliens(10, "Verde");

		// 10 * 0.10 = 1.0
		assertEquals(1.0, alien.getPrecioExtremidad(), DELTA);
	}

	// Precio del ojo = tamaño * 0.05
	@Test
	public void crearAlien_precioOjoEsTamanioPorCincoCentesimas() {
		Aliens alien = new Aliens(10, "Verde");

		// 10 * 0.05 = 0.5
		assertEquals(0.5, alien.getPrecioOjo(), DELTA);
	}

	// Los precios usan el tamaño ajustado al mínimo, no el valor recibido
	@Test
	public void crearAlien_tamanioMenorAlMinimo_preciosUsanTamanioAjustado() {
		Aliens alien = new Aliens(2, "Verde");

		// Tamaño ajustado a 5
		assertEquals(1.0, alien.getPrecioCuerpo(), DELTA); // 5 * 0.20
		assertEquals(0.5, alien.getPrecioExtremidad(), DELTA); // 5 * 0.10
		assertEquals(0.25, alien.getPrecioOjo(), DELTA); // 5 * 0.05
	}

	// Los precios usan el tamaño ajustado al máximo, no el valor recibido
	@Test
	public void crearAlien_tamanioMayorAlMaximo_preciosUsanTamanioAjustado() {
		Aliens alien = new Aliens(50, "Verde");

		// Tamaño ajustado a 30
		assertEquals(6.0, alien.getPrecioCuerpo(), DELTA); // 30 * 0.20
		assertEquals(3.0, alien.getPrecioExtremidad(), DELTA); // 30 * 0.10
		assertEquals(1.5, alien.getPrecioOjo(), DELTA); // 30 * 0.05
	}

	// Precios con el tamaño mínimo exacto (5)
	@Test
	public void crearAlien_tamanioMinimo_calculaPreciosCorrectos() {
		Aliens alien = new Aliens(5, "Verde");

		assertEquals(1.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(0.5, alien.getPrecioExtremidad(), DELTA);
		assertEquals(0.25, alien.getPrecioOjo(), DELTA);
	}

	// Precios con el tamaño máximo exacto (30)
	@Test
	public void crearAlien_tamanioMaximo_calculaPreciosCorrectos() {
		Aliens alien = new Aliens(30, "Verde");

		assertEquals(6.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(3.0, alien.getPrecioExtremidad(), DELTA);
		assertEquals(1.5, alien.getPrecioOjo(), DELTA);
	}

	// Precios con un tamaño intermedio que genera decimales
	@Test
	public void crearAlien_tamanioIntermedio_calculaPreciosConDecimales() {
		Aliens alien = new Aliens(17, "Verde");

		assertEquals(3.4, alien.getPrecioCuerpo(), DELTA); // 17 * 0.20
		assertEquals(1.7, alien.getPrecioExtremidad(), DELTA); // 17 * 0.10
		assertEquals(0.85, alien.getPrecioOjo(), DELTA); // 17 * 0.05
	}

	// El color no influye en los precios: mismo tamaño, mismos precios
	@Test
	public void crearAliensDeDistintoColor_mismoTamanio_mismosPrecios() {
		Aliens verde = new Aliens(12, "Verde");
		Aliens rojo = new Aliens(12, "Rojo");

		assertEquals(verde.getPrecioCuerpo(), rojo.getPrecioCuerpo(), DELTA);
		assertEquals(verde.getPrecioExtremidad(), rojo.getPrecioExtremidad(), DELTA);
		assertEquals(verde.getPrecioOjo(), rojo.getPrecioOjo(), DELTA);
	}

	// ===================== IMPRIMIR (para cubrir todo el código) =====================

	// Valida que imprimir() muestra los datos del alien por consola
	@Test
	public void imprimir_muestraDatosDelAlien() {
		PrintStream original = System.out;
		ByteArrayOutputStream captura = new ByteArrayOutputStream();
		System.setOut(new PrintStream(captura));

		try {
			new Aliens(10, "Verde").imprimir();
		} finally {
			System.setOut(original); // siempre se restaura la consola
		}

		String salida = captura.toString();
		assertTrue(salida.contains("Color: Verde"));
		assertTrue(salida.contains("Numero de Ojos: 0"));
		assertTrue(salida.contains("Precio de los Ojos: 0.5"));
	}
}
