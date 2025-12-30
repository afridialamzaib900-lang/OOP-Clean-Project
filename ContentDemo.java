import java.util.ArrayList;
import java.util.Scanner;
import java.time.Year;

public class ContentDemo {
    public static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("Java Basics", 2023, 45, "HD"));
        items.add(new VideoLecture("OOP Principles", 2022, 60, "4K"));
        items.add(new PodcastEpisode("Tech Talks", 2023, 30, "Alex Johnson"));
        items.add(new PodcastEpisode("Code Reviews", 2022, 45, "Sam Wilson"));

        int currentYear = Year.now().getValue();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter current year (or press Enter for " + currentYear + "): ");
        String input = scanner.nextLine();

        if (!input.trim().isEmpty()) {
            try {
                currentYear = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid year, using current year: " + currentYear);
            }
        }
        scanner.close();

        for (ContentItem item : items) {
            System.out.println(item.toString() + " | licenseCost=" + item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable downloadable = (Downloadable) item;
                downloadable.download();
                System.out.println("Max downloads/day: " + downloadable.getMaxDownloadsPerDay());
            }
            System.out.println();
        }
    }
}
