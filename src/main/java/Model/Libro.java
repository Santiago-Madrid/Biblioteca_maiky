package Model;

import java.util.Scanner;

public class Libro {
    private String isbn ;
    private  String titulo ;
    private int autor_id ;
    private int año_publicacion ;
    private int cantidad_total ;
    private int cantidad_disponible ;

    public Libro(String isbn, String titulo, int autor_id, int año_publicacion, int cantidad_total, int cantidad_disponible) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor_id = autor_id;
        this.año_publicacion = año_publicacion;
        this.cantidad_total = cantidad_total;
        this.cantidad_disponible = cantidad_disponible;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAutor_id() {
        return autor_id;
    }

    public void setAutor_id(int autor_id) {
        this.autor_id = autor_id;
    }

    public int getAño_publicacion() {
        return año_publicacion;
    }

    public void setAño_publicacion(int año_publicacion) {
        this.año_publicacion = año_publicacion;
    }

    public int getCantidad_total() {
        return cantidad_total;
    }

    public void setCantidad_total(int cantidad_total) {
        this.cantidad_total = cantidad_total;
    }

    public int getCantidad_disponible() {
        return cantidad_disponible;
    }

    public void setCantidad_disponible(int cantidad_disponible) {
        this.cantidad_disponible = cantidad_disponible;
    }



@SuppressWarnings("resource")
    public static Libro crearLibro(Autor autor){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el isbn del libro por favor: ");
        String isbn = scanner.nextLine();
        System.out.print("Ingrese el titulo del libro por favor: ");
        String titulo = scanner.nextLine();
        System.out.print("Ingrese el año de publicacion del libro por favor: ");
        int año = scanner.nextInt();
        System.out.print("Ingrese la cantidad total del libro por favor: ");
        int cantidadTotal = scanner.nextInt();
        System.out.print("Ingrese la cantidad disponible del libro por favor: ");
        int cantidadDisponible = scanner.nextInt();
        Libro libro = new Libro(isbn,titulo,autor.getId(),año,cantidadTotal,cantidadDisponible);
        return libro ;
        
    }

}
