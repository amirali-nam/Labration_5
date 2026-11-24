package ui;

import java.util.Scanner;

public class MovieMenu
{
    private int choice;
    private String keyWord;
    private int numberReview;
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

        choice = filterInt();

        filterInt1();


        switch (choice)
        {
            case 1:

                System.out.print("Enter a key word: ");
                keyWord = filterString();

                break;
            case 2:
                System.out.print("Enter minumum review score (1 - 5): ");
                numberReview = filterInt();
                break;
            case 3:
                System.out.println("Add Movie");
                break;
            case 4:
                System.out.println("Close program!");
                break;

        }
    }
    private int filterInt()
    {

        while(!(sc.hasNextInt()))
        {
            sc.next();
            System.out.println("invalid option");

        }

        return sc.nextInt();
    }
    private String filterString()
    {
        while (!(sc.hasNextLine()))
        {
            sc.next();
            System.out.println("invalid option");

        }
        return sc.nextLine();
    }
    private int filterInt1()
    {
        while(!(choice>=1 && choice<=4))

        {
            System.out.println("invalid option");
            choice = filterInt();
        }
        return filterInt();
    }
}
