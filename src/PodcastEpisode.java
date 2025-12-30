public class PodcastEpisode extends ContentItem implements Downloadable {
    private String hostName;

    public PodcastEpisode(String title, int year, int durationMinutes, String hostName) {
        super(title, year, durationMinutes);
        this.hostName = hostName;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int ageFactor = (getAge(currentYear) <= 2) ? 3 : 1;
        return (0.03 * getDurationMinutes()) + ageFactor;
    }

    public void download() {
        System.out.println("Downloading podcast by " + hostName + "...");
    }

    public int getMaxDownloadsPerDay() { return 10; }
}