package ui;

import logic.MovieDatabase;
import model.Movie;
import java.util.List;
import java.util.Scanner;



public class MovieMenu
{
    private int choice;
    private String keyWord;
    private int numberReview;
    private Scanner sc = new Scanner(System.in);
    private MovieDatabase dataBase;





    public MovieMenu(MovieDatabase dataBase) {
        this.dataBase = dataBase;
    }



    public void askUser()
    {
        System.out.println("*** MOVIE DATABASE ***");
        System.out.println("_______________________");
        System.out.println("1. Search Title");
        System.out.println("2. Search review score");
        System.out.println("3. Add Movie");
        System.out.println("_______________________");
        System.out.println("4. Close program!");

        choice = filterInt();

        filterInt1();


        switch (choice)
        {
            case 1:

                System.out.print("Enter a key word: ");
                sc.nextLine();
                keyWord = filterString();
                List<Movie> found = dataBase.searchByTitle(keyWord);


                if (found.isEmpty())
                {
                    System.out.println("No movies found.");
                } else
                {
                    for (Movie movie : found)
                    {
                        System.out.println(movie);
                    }
                }

                break;
            case 2:
                System.out.print("Enter minumum review score (1 - 5): ");
                numberReview = filterInt();
                List<Movie> foundInt = dataBase.searchByReview(numberReview);

                if (foundInt.isEmpty())
                {
                    System.out.println("No movies found.");
                } else
                {
                    for (Movie movie : foundInt)
                    {
                        System.out.println(movie);
                    }
                }
                break;
            case 3:
                System.out.println("Add Movie");
                break;
            case 4:
                System.out.println("Close program!");
                break;

        }
    }

    /**
     * this is a filter for numbers!, that user can not write a word instead.
     *
     * @return input
     */
    private int filterInt()
    {

        while(!(sc.hasNextInt()))
        {
            sc.nextLine();
            System.out.println("invalid option");

        }

        return sc.nextInt();
    }

    /**
     * this is input for Strings !
     *
     * @return input
     */
    private String filterString()
    {
        while (!(sc.hasNextLine()))
        {
            sc.next();
            System.out.println("invalid option");

        }
        return sc.nextLine();
    }

    /**
     * this is a filter for numbers between 1-4
     *
     * @return choice = that is the input of the user
     */
    private int filterInt1()
    {
        while(!(choice>=1 && choice<=4))

        {
            System.out.println("invalid option");
            choice = filterInt();
        }
        return choice;
    }
}
