package app;
import java.util.Scanner;

import logic.MovieDatabase;
import model.Movie;
import ui.MovieMenu;

public class Main
{
    public static void main(String[] args)
    {
//        Movie mv = new Movie();
        MovieMenu mM = new MovieMenu();

        MovieDatabase db = new MovieDatabase();
        db.addMovie(new Movie("Matrix", 5));
        db.addMovie(new Movie("Terminator 2 - Judgment Day", 4));
        db.addMovie(new Movie("The Shawshank Redemption", 5));

        for (Movie m : db.searchByTitle("at")) {
            System.out.println(m);
        }




        mM.askUser();





    }
}