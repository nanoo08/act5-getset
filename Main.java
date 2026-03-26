package TrabajoDeChiara;

import TrabajoDeNadia.Libro;

public class Main {
	
	public static void main(String[] args) {
		
		Libro novela1 = new Libro("Don quijote","Miguel de Cervantes",321, 3 );
		System.out.println("------------------------------------");
		novela1.setTitulo("la galatea".toUpperCase());
		System.out.println(novela1.MostrarDatos());
		novela1.Prestamo();
		novela1.Devolucion();
		
			
	
	Libro novela2 = new Libro();
	System.out.println();
	
	novela2.setTitulo("la arcadia".toUpperCase());
	novela2.setAutor(" Lope de Vega");
	novela2.setISBN(824);
	novela2.setEjemplares(7);
	
	
	System.out.println("------------------------------------");
	System.out.println(novela2.MostrarDatos());
	novela2.Prestamo();
	novela2.Devolucion();
		
	Libro novela3 = new Libro();
	novela3.setTitulo("Bucólicas".toUpperCase());
	novela3.setAutor("Virgilio");
	novela3.setISBN(728);
	novela3.setEjemplares(5);
	
	System.out.println("------------------------------------");	
	System.out.println(novela3.MostrarDatos());
	novela3.Prestamo();
	novela3.Devolucion();
		
		
		Libro novela4 = new Libro(novela2);
		System.out.println("------------------------------------");	
		System.out.println(novela4.MostrarDatos());
		novela4.Prestamo();
		novela4.Devolucion();
			
		
		Libro novela5 = new Libro();
		novela5.setTitulo("La muerte de Virgilio".toUpperCase());
		novela5.setAutor("Hermann Broch");
		novela5.setISBN(935);
		novela5.setEjemplares(0);
		
		System.out.println("------------------------------------");	
		System.out.println(novela5.MostrarDatos());
		novela5.Prestamo();
		novela5.Devolucion();
			
		
		
		
		
		
		
		
		
		
		
	}

}

