//
import java.sql.SQLException;
import java.util.Scanner;

//
public class DeletingMovieDetails {

    //
    public static void main(String[] args) throws SQLException {

        //
        Scanner scanner =  new Scanner(System.in);
        MoviesDAO mDAO = new MoviesDAO();

        //
        System.out.println("\n *** Deleting Movie Data ***");

        //User-specified input to delete specific movie details
        System.out.print("Enter Movie ID to  Delete : ");
        int id = scanner.nextInt();


        // Calling the method to search (specified by a user) and print out details of a movie
        mDAO.SearchMoviebyId(id);
        // Deleting the mo
        mDAO.DeleteMoviebyId(id);




    }
}
