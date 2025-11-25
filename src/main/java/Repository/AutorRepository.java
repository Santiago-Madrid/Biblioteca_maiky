package Repository;

import Db.Conexion;
import Model.Autor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AutorRepository {
    public void insertarAutor(Autor autor){
        String sql ="INSERT INTO autores (nombre, nacionalidad) VALUES (?,?)";

        try(Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, autor.getNombre());
            preparedStatement.setString(2,autor.getNacionalidad());

            preparedStatement.executeUpdate();
            System.out.println("Autor Añadido Con Exito!");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Autor> listarAutores(){
        String sql = "SELECT * FROM autores";
        List<Autor> autores= new ArrayList<>();

        try(Connection connection = Conexion.getConnection()){

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()){
                autores.add(new Autor(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("nacionalidad")
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        return autores;
    }

    public Autor buscarAutor(int id){
        String sql ="SELECT * FROM autores WHERE id=?";
        Autor autor=null;

        try (Connection connection = Conexion.getConnection()){
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1,id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()){
                autor= new Autor(
                            resultSet.getInt("id"),
                            resultSet.getString("nombre"),
                            resultSet.getString("nacionalidad")
                        );
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        return autor;
    }
}
