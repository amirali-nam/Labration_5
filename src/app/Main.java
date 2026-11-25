package app;

import java.io.IOException;
import logic.MovieDatabase;
import ui.MovieMenu;
import java.nio.file.Path;



public class Main
{
    public static void main(String[] args) throws IOException
    {

        MovieDatabase dataBase = new MovieDatabase(Path.of("movies.txt"));
        MovieMenu menu = new MovieMenu(dataBase);



            menu.start();











    }
}