package perrosPaso1;

 /*
  * MOLDE DE LOS PERROS --> CAMBIOS DESDE GITHUB
  * Para probar cambios realizados en repositorios externos, en este caso, el centralizado
  */
public class Perro {
  // ZONA DE ATRIBUTOS: CARACTERÍSTICAS --> raza, tamanio, edad, color
  // Declaramos pero NO inicializamos los atributos (como las variables)
	String raza;
	String tamanio; // Posibles valores: grande, mediano, pequeño
	int edad;
	String color;   // Posibles valores: blanco, negro, marrón
	
	// ZONA DE MÉTODOS: ACCIONES O COMPORTAMIENTOS
	// Acción dormir --> muestra por pantalla Zzzziiiiii
	// Acción ladrar --> muestra por pantalla Guau, guau, guau
	// Acción mostrarInfo --> muestra las características (atributos) del objeto
	
	public void dormir() {
		System.out.println("Zzzzziiiiiiii");
	}
	
	public void ladrar() {
		System.out.println("Guau, guau, guau");
	}
	
	public void comer() {
		System.out.println("Ñam, ñam, ñam");
	}
	
	public String getInfo() {
		return "Soy el perro de raza: " + raza + ", tamaño: " + tamanio 
				+ ", edad " + edad + " años y color " + color;
	}
	
}
