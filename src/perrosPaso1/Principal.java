package perrosPaso1;

import java.util.Scanner;

public class Principal {

	// Método que haga la lectura de datos de entrada
	public static int leerDatos(Scanner sc, String leyenda) {
			int numero = 0;
			
			System.out.println();
			// Mostrar la leyenda
			System.out.println(leyenda);

			// Leer un número o un dato mediante nextInt()
		    numero = sc.nextInt();	
		
		    return numero;
	}
		
	public static void main(String[] args) {
		// CONSTRUIR Y USAR LOS OBJETOS PERRO

		// CONSTRUIR UN OBJETO PERRO
		Perro perro1 = new Perro();
		System.out.println("Paso 1");
		
		// USAMOS EL OBJETO PERRO
		// Acceder a sus atributos
		perro1.raza ="Maltés";
		perro1.tamanio = "pequeño";
		perro1.edad = 2;
		perro1.color = "blanco";
		// Llamar o invocar sus métodos.
		System.out.println("Paso 2");
		
		perro1.dormir();
		perro1.ladrar();
		perro1.comer();
		System.out.println(perro1.getInfo());
		
		Perro perro2 = new Perro();
		perro2.raza ="Pekinés";
		perro2.tamanio = "mediano";
		
		perro2.edad = 4;
		perro2.color = "negro";
		perro2.dormir();
		perro2.ladrar();
		perro2.comer();
		System.out.println(perro2.getInfo());	    
		
	}

}
