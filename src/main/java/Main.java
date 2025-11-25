
import Model.Autor;
import Model.Libro;
import Repository.AutorRepository;
import Repository.LibroRepository;

import java.util.Scanner;
@SuppressWarnings("resource")
public class Main {
       public static void main (String[] args){
           Scanner scanner = new Scanner(System.in);
           AutorRepository autorRepository = new AutorRepository();
           LibroRepository libroRepository = new LibroRepository();
           boolean menu=true;
           while ( menu) {
               System.out.println("Ingrese la opcion que desea hacer: 1.Añadir Libro" +"\n"+ "2.salir");
               int opcion = scanner.nextInt();
               switch (opcion){
                   case 1:
                        System.out.println("Añadir libro con: 1.Autor Nuevo" +"\n"+ "2.Autor Existente");
                        int opcion2=scanner.nextInt();
                        switch (opcion2){
                            case 1:
                                Autor autorCreado=Autor.crearAutor();
                                autorRepository.insertarAutor(autorCreado);
                            case 2:
                                Autor.imprimirAutores(autorRepository);
                                System.out.println("Ingrese el ID del autor del libro: ");
                                int id= scanner.nextInt();
                                Autor autorBuscado = autorRepository.buscarAutor(id);
                                Libro libroAutorExis = Libro.crearLibro(autorBuscado);
                                libroRepository.insertarLibros(libroAutorExis);
                                break;
                            default:
                                System.out.println("Opcion invalida!");
                        }
                        break;
                   case 2 :
                       menu=false;
                       break;
                   default :
                       System.out.println("Opcion invalidad");
               }
           }
           
       }
}
