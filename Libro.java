package TrabajoDeChiara;

public class Libro {

	String titulo;
	String Autor;
	int ISBN;
	int Ejemplares;

	
	
	
	public Libro() {
		
	}


	public Libro(String titulo, String autor, int iSBN, int ejemplares) {
		super();
		this.titulo = titulo;
		Autor = autor;
		ISBN = iSBN;
		Ejemplares = ejemplares;
	}

//Constructor copia 
	 public Libro(Libro l) {
	        this.titulo = l.titulo;
	        this.Autor = l.Autor;
	        this.ISBN = l.ISBN;
	        this.Ejemplares = l.Ejemplares;
	       
	    }


	 public String getTitulo() {
		 return titulo;
	 }


	 public void setTitulo(String titulo) {
		 this.titulo = titulo;
	 }


	 public String getAutor() {
		 return Autor;
	 }


	 public void setAutor(String autor) {
		 Autor = autor;
	 }


	 public int getISBN() {
		 return ISBN;
	 }


	 public void setISBN(int iSBN) {
		 ISBN = iSBN;
	 }


	 public int getEjemplares() {
		 return Ejemplares;
	 }


	 public void setEjemplares(int ejemplares) {
		 Ejemplares = ejemplares;
	 }

	
	 public String MostrarDatos() {
		return "Libro [titulo=" + titulo + ", Autor=" + Autor + ", ISBN=" + ISBN + ", Ejemplares=" + Ejemplares + "]";
	 }
	 
	 
	 public boolean Prestamo() {
		if (Ejemplares >= 1) {
			Ejemplares--;
			
			System.out.println("se pudo presto con éxito y");
			return true;
		} else {
			
			System.out.println("No hay stock y");
			
			return false;

		}
		 
		 
	 }
	 
	 
	 public boolean Devolucion() { 
	
		 if (Ejemplares == 0) {
			 System.out.println("No hay devolucion");
				return false;
				
				
			} else {
				Ejemplares++;
				System.out.println("devolucion con éxito");
				 return true;		
			}
	 }
	 }
		
	 
		 
		
		
		

		