package Repository;

import Db.Conexion;
import Model.Libro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LibroRepository {


    public  void insertarLibros(Libro libro){
        String sql = "INSERT INTO libros (isbn, titulo, autor_id, año_publicacion, cantidad_total, cantidad_disponible)  VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = Conexion.getConnection()){
            PreparedStatement preparedStatement =connection.prepareStatement(sql);

            preparedStatement.setString(1,libro.getIsbn());
            preparedStatement.setString(2,libro.getTitulo());
            preparedStatement.setInt(3,libro.getAutor_id());
            preparedStatement.setInt(4,libro.getAño_publicacion());
            preparedStatement.setInt(5,libro.getCantidad_total());
            preparedStatement.setInt(6,libro.getCantidad_disponible());

            preparedStatement.executeUpdate();
            System.out.println("Libro Añadido Con Exito!");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }



}
