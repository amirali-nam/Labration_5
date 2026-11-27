package model;



public class Movie
{
    private final String title;
    private final int review;


    public Movie(String title, int review)
    {
     this.title=title;
     this.review=review;
    }





    public String getTitle()
    {
        return title;
    }

    public int getReview()
    {
        return review;
    }



    @Override
    public String toString()
    {
        return "Title: "+title+" Review score: "+review+"/5";
    }








}
