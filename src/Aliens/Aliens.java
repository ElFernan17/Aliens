package Aliens;

public class Aliens {

	private int tamanio;
	private String color;
	private int numeroOjos;
	private int numeroBrazos;
	private int numeroPies;
	private double precioExtremidad;
	private double precioOjo;
	private double precioCuerpo;
	
	private double precioTotal = 0;
	
	public Aliens(int tamanio, String color) {

		this.color = color;

		if (tamanio < 5) {

			this.tamanio = 5;

		} else if (tamanio > 30) {

			this.tamanio = 30;

		} else {

			this.tamanio = tamanio;

		}

		this.precioCuerpo = this.tamanio * 0.20;
		this.precioExtremidad = this.tamanio * 0.10;
		this.precioOjo = this.tamanio * 0.05;

	}

	public int getTamanio() {
		return tamanio;
	}

	public String getColor() {
		return color;
	}

	public int getNumeroOjos() {
		return numeroOjos;
	}

	public int getNumeroBrazos() {
		return numeroBrazos;
	}

	public int getNumeroPies() {
		return numeroPies;
	}

	public double getPrecioExtremidad() {
		return precioExtremidad;
	}

	public double getPrecioOjo() {
		return precioOjo;
	}

	public double getPrecioCuerpo() {
		return precioCuerpo;
	}
	
	public double getPrecioTotal() {
		return precioTotal;
	}


	public void imprimir() {

		System.out.println("Tamaño: " + tamanio);
		System.out.println("Color: " + color);
		System.out.println("Numero de Ojos: " + numeroOjos);
		System.out.println("Numero de Brazos: " + numeroBrazos);
		System.out.println("Numero de Pies: " + numeroPies);
		System.out.println("Precio de las Extremidades: " + precioExtremidad);
		System.out.println("Precio de los Ojos: " + precioOjo);
		System.out.println("Precio del Cuerpo: " + precioCuerpo);
		System.out.println("Precio Total: " + precioTotal);

	}

	public boolean agregarBrazos(int numeroBrazos) {

		if (numeroBrazos + this.numeroPies + this.numeroBrazos <= 10) {

			this.numeroBrazos = this.numeroBrazos + numeroBrazos;
			calcularPrecioTotal();
			return true;

		} else {

			return false;

		}
	}

	public boolean agregarPiernas(int numeroPies) {

		if (numeroPies + this.numeroBrazos + this.numeroPies <= 10) {

			this.numeroPies = this.numeroPies + numeroPies;
			calcularPrecioTotal();
			return true;

		} else {

			return false;

		}

	}
	
	public boolean agregarOjos(int numeroOjos) {
		
		int maximoOjos = 0;
		
		if (this.tamanio <= 10 && this.tamanio >= 5) {
			
			maximoOjos = 3;
			
		} else if (this.tamanio <= 20 && this.tamanio > 10) {
			
			maximoOjos = 5;
			
		} else if (this.tamanio <= 30 && this.tamanio > 20) {
			
			maximoOjos = 7;
			
		}
		
		
		
		if (numeroOjos > maximoOjos) {
			
			return false;
			
		} else if (numeroOjos <= maximoOjos) {
			
			this.numeroOjos = numeroOjos;
			calcularPrecioTotal();
			return true;
			
		} else {
			
			return false;
			
		}
		
		
	}
	
	public void calcularPrecioTotal() {
		
		double precioTotal = 0;
		
		precioTotal = precioTotal + precioCuerpo;
		
		precioTotal = precioTotal + precioExtremidad * (numeroBrazos + numeroPies);
		
		precioTotal = precioTotal + (precioOjo * numeroOjos);
		
		this.precioTotal = precioTotal;
		
	}
	

}
