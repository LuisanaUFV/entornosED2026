package perrosPaso2;

 /*
  * MOLDE DE LOS PERROS
  */
public class Perro {
  // ZONA DE ATRIBUTOS: CARACTERÍSTICAS --> raza, tamanio, edad, color
  // Declaramos pero NO inicializamos los atributos (como las variables)
	private String raza;
	private String tamanio; // Posibles valores: grande, mediano, pequeño
	private int edad;
	private String color;   // Posibles valores: blanco, negro, marrón

	// ZONA DE CONSTRUCTORES
	public Perro (String r, String t, int e, String c) {
		raza = r;
		tamanio = t;
		edad = e;
		color = c; 
	}
	
	public Perro (String r, String t, String c) {
		raza = r;
		tamanio = t;
		color = c;
	}
	
	
	// ZONA DE MÉTODOS: ACCIONES O COMPORTAMIENTOS
	// Getters y setters
	public String getRaza() {
		return raza;
	}
	public void setRaza(String r) {
		raza = r;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int e) {
		edad = e;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String c) {
		color = c;
	}

	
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
