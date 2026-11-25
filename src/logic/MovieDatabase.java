package logic;

import model.Movie;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MovieDatabase
{
    private List<Movie> movies = new ArrayList<>();
    private Path filePath;



    /**
     * this method is for the file path that can be changed in main.java.
     *
     * @param filePath this is where the database can be.
     */
    public MovieDatabase(Path filePath)
    {
        this.filePath = filePath;
    }




    /**
     * this is made for loading data into the database.
     *
     * @throws IOException this is tells if it didnt find the filepath.
     */
    public void load() throws IOException
    {
        List<String> lines = Files.readAllLines(filePath);

        for (String line : lines)
        {
            String[] parts = line.split(";");
            String title = parts[0];
            int review = Integer.parseInt(parts[1]);
            movies.add(new Movie(title, review));
        }
    }


    /**
     * this method saves the movies that the user gives to the database.
     *
     * @throws IOException if the file path did not recognaised give an error.
     */
    public void save() throws IOException
    {
        List<String> lines = new ArrayList<>();

        for (Movie movie : movies)
        {
            lines.add(movie.getTitle()+";"+movie.getReview());
        }

        Files.write(filePath, lines);

    }


    /**
     * this method is for adding movies in to the list and (movie.txt) in this case.
     *
      * @param movie is the movie that the user will give.
     */
    public void addMovie(Movie movie)
    {
        movies.add(movie);
    }


    /**
     * this method is for searchTitles.
     *
     * @param keyWord if the words are in the name or title it will bring them up.
     * @return the same name and word.
     */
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


    /**
     * this is for a review search.
     *
     * @param numberReview this is the number that user will give to the program.
     * @return the answer and reviews that are the same or more.
     */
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
