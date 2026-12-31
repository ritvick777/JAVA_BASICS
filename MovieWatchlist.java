import java.util.*;

public class MovieWatchlist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> movies = new ArrayList<>();
        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");
        System.out.println("Watchlist: " + movies);

        System.out.print("Enter new movie name: ");
        String movie = sc.nextLine();
        System.out.print("Enter position (index) to add: ");
        try {
            movies.add(Integer.parseInt(sc.nextLine()), movie);
        } catch (IndexOutOfBoundsException | NumberFormatException e) {
            System.out.println("Invalid index! Movie not added.");
        }

        System.out.print("Enter movie to remove: ");
        if (movies.remove(sc.nextLine())) {
            System.out.println("Movie removed.");
        } else {
            System.out.println("Movie not found.");
        }

        System.out.print("Enter movie to search: ");
        System.out.println("Present: " + movies.contains(sc.nextLine()));

        System.out.print("Enter index to display: ");
        try {
            System.out.println("Movie: " + movies.get(Integer.parseInt(sc.nextLine())));
        } catch (IndexOutOfBoundsException | NumberFormatException e) {
            System.out.println("Invalid index!");
        }

        Collections.sort(movies);
        System.out.println("Final Watchlist: " + movies);
        System.out.println("Total Movies: " + movies.size());
    }
}
