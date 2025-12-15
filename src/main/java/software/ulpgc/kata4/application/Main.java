package software.ulpgc.kata4.application;

import software.ulpgc.kata4.model.Movie;
import software.ulpgc.kata4.tasks.HistogramBuilder;
import software.ulpgc.kata4.viewmodel.Histogram;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = new RemoteMovieLoader(Main::fromTsv).loadAll();
        Histogram histogram = new HistogramBuilder(movies).build(Movie::year);
        for (int bin: histogram)
            System.out.println("Year: " + bin + " | " + histogram.count(bin) + " movies.");
    }

    private static Movie fromTsv(String line) {
        return fromTsv(line.split("\t"));
    }

    private static  Movie fromTsv(String[] split) {
        return  new Movie(
                split[2],
                toInt(split[5]),
                toInt(split[7])
        );
    }

    private static  int toInt(String s) {
        if (s.equals("\\N")) return -1;
        return Integer.parseInt(s);
    }
}
