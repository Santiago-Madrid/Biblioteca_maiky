package Model;

import Repository.AutorRepository;

import java.util.List;
import java.util.Scanner;

public class Autor {
    private int id ;
    private String nombre ;
    private String nacionalidad ;

    public Autor(int id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

@SuppressWarnings("resource")
    public static Autor crearAutor(){
    Scanner scanner= new Scanner(System.in);
        System.out.println("Ingrese el nombre del autor por favor: ");
        String nombre= scanner.nextLine();
        System.out.println("Ingrese la nacionalidad del autorpot favor: ");
        String nacionalidad=scanner.nextLine();
        Autor autor = new Autor(nombre,nacionalidad);
        return autor ;
    }

    public static void imprimirAutores(AutorRepository autorRepository){
        List<Autor> listarAutores = autorRepository.listarAutores();
        for(Autor autor : listarAutores){
            System.out.println(autor);
        }
    }

    @Override
    public String toString() {
        return String.format(
                "\n+-------------------------------+\n" +
                        "|            AUTOR             |\n" +
                        "+-------------------------------+\n" +
                        "| ID            | %-12d |\n" +
                        "| Nombre        | %-12s |\n" +
                        "| Nacionalidad  | %-12s |\n" +
                        "+-------------------------------+\n",
                id, nombre, (nacionalidad != null ? nacionalidad : "N/A")
        );
    }


}
