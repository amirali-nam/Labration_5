package ui;

import java.util.Scanner;

public class MovieMenu
{
    private int choice;
    private Scanner sc = new Scanner(System.in);






    public void askUser()
    {
        System.out.println("*** MOVIE DATABASE ***");
        System.out.println("_______________________");
        System.out.println("1. Search Title");
        System.out.println("2. Search review score");
        System.out.println("3. Add Movie");
        System.out.println("_______________________");
        System.out.println("4. Close program!");

        choice = filter();

        while(!(choice>=1 && choice<=4))
        {
            System.out.println("invalid option");
            choice = filter();
        }



        switch (choice)
        {
            case 1:
                System.out.println("Search Title");
                break;
            case 2:
                System.out.println("Search review score");
                break;
            case 3:
                System.out.println("Add Movie");
                break;
            case 4:
                System.out.println("Close program!");
                break;
            default:
                System.out.print("Fake answer!! ");
        }
    }
    private int filter()
    {

        while(!(sc.hasNextInt()))
        {
            sc.next();
            System.out.println("invalid option");

        }

        return sc.nextInt();
    }
}
