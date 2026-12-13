public class VideoGame extends MediaItem{
    private static final double FEE_PER_DAY = 1.50;
    private static final double MAX_FEE = 50.00;
    
    private final String developer; 
    private final String platform;
    private final String esrbRating;


    public VideoGame(String title, int year, double rating, String developer, String platform, String esrbRating){
        super(title, year, rating);
        this.developer = developer;
        this.platform = platform;
        this.esrbRating = esrbRating;
 
    }

    public String getDeveloper() { return developer;}
    public String getPlatform() { return platform; }
    public String getEsrbRating() {return esrbRating;}
    
     @Override
    public double calculateLateFee(int daysLate) {
        return Math.min(daysLate * FEE_PER_DAY, MAX_FEE);

    }

    @Override
    public int getLoanPeriodDays() {return 14; }

    @Override 
    public String getType() { return "VideoGame"; }

    @Override
    public String getDetails() {
        return developer + ", " + platform + " ESRB " + esrbRating;
    }

 } 

