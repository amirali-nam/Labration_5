package app;
import java.util.Scanner;
import model.Movie;
import ui.MovieMenu;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Movie mv = new Movie();
        MovieMenu mM = new MovieMenu();

        mM.askUser();




    }
}