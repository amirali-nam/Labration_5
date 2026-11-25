package app;

import java.io.IOException;
import java.util.Scanner;
import logic.MovieDatabase;
import model.Movie;
import ui.MovieMenu;
import java.nio.file.Path;



public class Main
{
    public static void main(String[] args) throws IOException
    {
        //Movie mv = new Movie();

        MovieDatabase dataBase = new MovieDatabase(Path.of("movies.txt"));

        MovieMenu menu = new MovieMenu(dataBase);
        menu.start();

        menu.askUser();









    }
}