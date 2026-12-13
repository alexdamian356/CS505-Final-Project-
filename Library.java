import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Library {
    private final List<MediaItem> items = new ArrayList<>();
  

    public void addItem(MediaItem item) {
        items.add(item);
    }

    public int size() { return items.size(); }

    public MediaItem getItem(int index ) { return items.get(index); }

// Sorting of the library

public void sortByTitle(){
    items.sort(Comparator.comparing(MediaItem::getTitle, String.CASE_INSENSITIVE_ORDER));
}

public void sortByYear() {
    items.sort(Comparator.comparingInt(MediaItem::getYear));

}

public void sortByRating() {
    //highest rating is going to go first 
    items.sort(Comparator.comparingDouble(MediaItem::getRating).reversed());
}

//this next code will be for the display
public void displayAll(){
    if (items.isEmpty()){
        System.out.println("\nThe library is empty.");
        return;
    }
    System.out.println();
    System.out.printf("%-4s %-7s %-28s %6s %-7s %-40s %-9s%n" , "#", "Type", "Title", "Year", "Rating", "Details", "Loan Days");
    System.out.println("-".repeat(106));
    for (int i = 0; i < items.size(); i++) {
        MediaItem m = items.get(i);
        System.out.printf("%-4d %-7s %-28s %6d %-7.1f %-40s %-9d%n", i + 1, m.getType(), m.getTitle(), m.getYear(), m.getRating(), m.getDetails(), m.getLoanPeriodDays());
    }
    System.out.println("-".repeat(106));
    System.out.println("Total items: " + items.size());
}

}