public class Booking {
    private Viewer viewer;
    private Movie movie;
    private int row;
    private int seatNumber;

    private String status;
    private String reason;

    public Booking(Viewer viewer, Movie movie, int row, int seatNumber){
        this.viewer = viewer;
        this.movie = movie;
        this.row = row;
        this.seatNumber=seatNumber;
        this.status="NEW";
    }

    public void bookTicket(){
        if(viewer.getAge()< movie.getAgelimit()){
            status = "DENIED";
            reason = "Age restriction "+ movie.getAgelimit()+"+";
            return;
        }
        status = "BOOKED";
        reason = "None";
    }

    @Override
    public String toString() {
        return "Booking info:\n" +
                "Viewer: "+viewer.getName()+" ("+viewer.getAge()+" years)\n"+
                "Movie: "+movie.getTitle()+" ("+movie.getAgelimit()+ "+)\n"+
                "Seat: Row " + row+ ", Seat "+ seatNumber + "\n"+
                "Price: $" + movie.getPrice()+"\n"+
                "Status: "+ status+"\n"+
                "Reason: "+ reason;
    }
}