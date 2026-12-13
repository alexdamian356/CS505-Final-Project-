//Start with an abstract class that allows multiple media items to be shared by the library
//each item will be given a title, rating, and release year
public abstract class MediaItem {
    private final String title;
    private final int year;
    private final double rating;

    public MediaItem(String title, int year, double rating) {
            this.title = title;
            this.year = year;
            this.rating = rating;
    }


public String getTitle() { return title; }
public int getYear()  { return year; }
public double getRating() { return rating; }


//each subclass will implement each on of these library systems differently
public abstract String getType();
public abstract double calculateLateFee(int daysLate);
public abstract int getLoanPeriodDays();

//provide item specific details 

public abstract String getDetails();

}