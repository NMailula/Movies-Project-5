
//
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//
public class MoviesDAO {

    //Method to search for a movie's details by ID
    public void SearchMoviebyId(int id) throws SQLException {

        //
        String DataSearchQuery = "SELECT * FROM movies WHERE Movie_ID = ?";

        //
        try(Connection connection = DataBaseConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(DataSearchQuery);){

            //
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            //
            if(resultSet.next()){

                System.out.println(
                        "\n| Movie ID: " + resultSet.getInt("Movie_ID") +
                                "\n| Title: " + resultSet.getString("Title") +
                                "\n| Genre: " + resultSet.getString("Genre") +
                                "\n| Release Date: " + resultSet.getDate("Release_Date") +
                                "\n------------"
                );
            }


        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    //Method to delete a movie's details by ID
    public void DeleteMoviebyId(int id) throws SQLException {

        //SQL query to delete specific movie details (deleting an entire column of data)
        String DataDeleteQuery = "DELETE FROM movies WHERE Movie_ID = ?";

        //
        try(Connection connection = DataBaseConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(DataDeleteQuery);){

            //
            preparedStatement.setInt(1, id);

            //Statement to execute the DataDeleteQuery command
            preparedStatement.executeUpdate();



        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
}
