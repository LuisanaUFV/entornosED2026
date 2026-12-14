package perrosPaso2;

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

		// CONSTRUIR UN OBJETO PERRO INDICANDO YA TODAS SUS CARACTERÍSTICAS
		// Usamos el constructor de la clase Perro
		Perro perro1 = new Perro("Maltés", "pequeño", 2, "blanco");
		
		perro1.setEdad(7);
		
		// USAMOS EL OBJETO PERRO
		// Llamar o invocar sus métodos.		
		perro1.dormir();
		perro1.ladrar();
		perro1.comer();
		System.out.println(perro1.getInfo());

		
		
		
		// Invocamos al constructor con 4 parámetros
		Perro perro2 = new Perro("Pekinés", "mediano", 4, "negro");

		perro2.dormir();
		perro2.ladrar();
		perro2.comer();
		System.out.println(perro2.getInfo());	    
		
		// Quiero instanciar un objeto perro sin saber su edad, voy a querer poder
		// hacerlo pasando solo 3 parámetros al constructor
		Perro perro3 = new Perro("Bulldog", "grande", "marrón");
		perro3.dormir();
		perro3.ladrar();
		perro3.comer();
		System.out.println(perro3.getInfo());
		
	}

}
