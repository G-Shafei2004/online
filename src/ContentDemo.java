import java.util.ArrayList;

public class ContentDemo {
    public static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();
        int currentYear = 2025;

        items.add(new VideoLecture("Java 101", 2024, 40, "HD"));
        items.add(new PodcastEpisode("Tech Talk", 2023, 25, "Bob"));

        for (ContentItem item : items) {
            System.out.println(item.toString() + " | Cost: " + item.getLicenseCost(currentYear));
            if (item instanceof Downloadable d) {
                d.download();
                System.out.println("Max Downloads: " + d.getMaxDownloadsPerDay());
            }
        }
    }
}