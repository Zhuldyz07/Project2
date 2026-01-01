import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in) ;

        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Zootopia 2",12,6.50,8.7));
        movies.add(new Movie("IT",18,10,6.9));
        movies.add(new Movie("Avatar 2",12,9.50, 8.3));
        movies.add(new Movie("Joker", 16,8.00,8.5));
        movies.add(new Movie("Frozen",6,5.40,7.9));

        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter your age: ");
        int age = scanner.nextInt();

        Viewer viewer = new Viewer(name,age);

        System.out.println("\nAvailable movies: ");
        for(Movie m : movies){
            if (viewer.getAge() >= m.getAgelimit()){
                System.out.println(m);
            }
        }

        movies.sort(Comparator.comparingDouble(Movie::getRating));
        System.out.println("\nSorted by rating:");
        for(Movie m : movies){
            System.out.println(m);
        }


        System.out.println("\nSearch movie by title: ");
        scanner.nextLine();
        String search = scanner.nextLine();

        for(Movie m : movies){
            if(m.getTitle().equalsIgnoreCase(search)){
                System.out.println("Found: "+ m);
            }
        }

        Person p = viewer;
        System.out.println("\nPerson role: "+ p.getRole());

        System.out.println("\nEnter movie title to book: ");
        String selectedTitle = scanner.nextLine();

        Movie selectedMovie = null;
        for (Movie m : movies){
            if(m.getTitle().equalsIgnoreCase(selectedTitle)){
                selectedMovie = m;
                break;
            }
        }
        if(selectedMovie == null){
            System.out.println("Movie not found.");
            return;
        }

        System.out.print("Enter row: ");
        int row = scanner.nextInt();

        System.out.print("Enter seat number: ");
        int seat = scanner.nextInt();

        Booking booking = new Booking(viewer, selectedMovie,row,seat);
        booking.bookTicket();

        System.out.println("\n"+ booking);
    }
}
