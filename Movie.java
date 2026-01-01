public class Movie {
    private String title;
    private int agelimit;
    private double price;
    private double rating;

    public Movie(String title, int agelimit, double price, double rating){
        this.title = title;
        this.agelimit = agelimit;
        this.price = price;
        this.rating = rating;
    }

    public String getTitle(){
        return title;
    }

    public int getAgelimit(){
        return agelimit;
    }

    public double getPrice(){
        return price;
    }

    public double getRating() {
        return rating;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAgelimit(int agelimit) {
        this.agelimit = agelimit;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return title + " | rating: "+ rating;
    }

    @Override
    public boolean equals(Object obj) {
        Movie movie = (Movie) obj;
        return title.equals(movie.title);
    }

    @Override
    public int hashCode() {
        return title.hashCode();
    }
}

