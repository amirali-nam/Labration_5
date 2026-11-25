package app;
import java.io.IOException;
import java.util.Scanner;

import logic.MovieDatabase;
import model.Movie;
import ui.MovieMenu;
import java.nio.file.Path;

public class Main
{
    public static void main(String[] args) throws IOException {
        //Movie mv = new Movie();
        MovieMenu mM = new MovieMenu();
        MovieDatabase db = new MovieDatabase(Path.of("movies.txt"));

       db.load();



        mM.askUser();





    }
}