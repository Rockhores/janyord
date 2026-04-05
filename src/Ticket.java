public class Ticket {
    Movie movie; //Aggregation
    int price;
    String seatnumber;
    String TimeMovie;
    String audio;
    String subtitle;
    String date; // เพิ่ม field วัน

    public Ticket(Movie movie, int price, String seatnumber, String timeMovie, String audio, String subtitle, String date) {
        this.movie = movie;
        this.price = price;
        this.seatnumber = seatnumber;
        this.TimeMovie = timeMovie;
        this.audio = audio;
        this.subtitle = subtitle;
        this.date = date;
    }

    public Ticket() {
        this.movie = null;
        this.price = 0;
        this.seatnumber = null;
        this.TimeMovie = null;
        this.audio = null;
        this.subtitle = null;
        this.date = null;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public int calculatePrice() {
        return price;
    }
    public String getSeatnumber() {
        return seatnumber;
    }
    public String getTimeMovie() {
        return TimeMovie; }
    public String getAudio() {
        return audio;
    }
    public String getSubtitle() {
        return subtitle;
    }
    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setSeatnumber(String seatnumber) {
        this.seatnumber = seatnumber;
    }

    public void setTimeMovie(String timeMovie) {
        TimeMovie = timeMovie;
    }

    public void setAudio(String audio) {
        this.audio = audio;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    @Override
    public String toString() {
        return movie.getName() +
                " || Seat: " + seatnumber +
                " || Time: " + TimeMovie +
                " || Date: " + date +
                " || Price: " + calculatePrice() +
                " || Audio: " + audio +
                " || Subtitle: " + subtitle;
    }
}