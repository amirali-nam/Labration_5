package logic;

import model.Movie;
import java.util.ArrayList;
import java.util.List;

public class MovieDatabase
{
    private List<Movie> movies = new ArrayList<>();

    public void addMovie(Movie movie)
    {
        movies.add(movie);
    }

    public List<Movie> searchByTitle(String keyWord)
    {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies)
        {
            if (movie.getTitle().toLowerCase().contains(keyWord.toLowerCase()))

            {
                result.add(movie);
            }
        }

        return result;
    }
    public List<Movie> searchByReview(int numberReview)
    {
        List<Movie> result = new ArrayList<>();

        for(Movie movie : movies)
        {
            if(movie.getReview() >= numberReview)

            {
            result.add(movie);
            }
        }
        return result;

        }



}
