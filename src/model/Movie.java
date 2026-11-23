package model;

import java.util.Scanner;
public class Movie
{
    private String title;
    private int review;
    private String movie;

    private int choice;
    private Scanner sc = new Scanner(System.in);


    public String getTitle()
    {
        return this.title=title;
    }

    public int getReview()
    {
        return this.review=review;
    }

    public String getMovie()
    {
        return this.movie=movie;
    }

    public int getChoice()
    {
        return this.choice=choice;
    }

    public int askUser(Scanner sc)
    {
        System.out.println("*** MOVIE DATABASE ***");
        System.out.println("_______________________");
        System.out.println("1. Search Title");
        System.out.println("2. Search review score");
        System.out.println("3. Add Movie");
        System.out.println("_______________________");
        System.out.println("4. Close program!");

        choice = filter(sc);

        switch (choice)
        {
            case 1:
                //System.out.println("Search Title");
                break;
            case 2:
              //  System.out.println("Search review score");
                break;
            case 3:
               // System.out.println("Add Movie");
                break;
            case 4:
                //System.out.println("Close program!");
        }
    }
    private int filter(Scanner sc)
    {
        while(!(choice<=4 && choice>=1))
        {
            sc.next();
            System.out.println("invalid option");

        }
        return askUser(sc);
    }




}
