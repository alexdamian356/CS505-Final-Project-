public class Book extends MediaItem {
    private static final double FEE_PER_DAY = 0.50;
    private static final double MAX_FEE = 15.00;
    
    private final String author; 
    private final int pageCount;

    public Book(String title, int year, double rating, String author, int pageCount){
        super(title, year, rating);
        this.author = author;
        this.pageCount = pageCount;
 
    }
    public String getAuthor() { return author; }
    public int getPageCount() { return pageCount;}

    @Override
    public double calculateLateFee(int daysLate) {
        return Math.min(daysLate * FEE_PER_DAY, MAX_FEE);

    }

    @Override
    public int getLoanPeriodDays() {return 25; }

    @Override 
    public String getType() { return "Book"; }

    @Override
    public String getDetails() {
        return author + ", " + pageCount + " pages";
    }


}