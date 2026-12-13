public class Movie extends MediaItem{
    private static final double FEE_PER_DAY = 1.50;
    private static final double MAX_FEE = 20.00;
    
    private final String director; 
    private final int runtimeMinutes;

    public Movie(String title, int year, double rating, String director, int runtimeMinutes){
        super(title, year, rating);
        this.director = director;
        this.runtimeMinutes = runtimeMinutes;
 
    }

    public String getDirector() { return director;}
    public int getRuntimeMinutes() { return runtimeMinutes; }
    
     @Override
    public double calculateLateFee(int daysLate) {
        return Math.min(daysLate * FEE_PER_DAY, MAX_FEE);

    }

    @Override
    public int getLoanPeriodDays() {return 5; }

    @Override 
    public String getType() { return "Movie"; }

    @Override
    public String getDetails() {
        return director + ", " + runtimeMinutes + " min";
    }

 } 