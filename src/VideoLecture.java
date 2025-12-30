public class VideoLecture extends ContentItem implements Downloadable {
    private String quality;

    public VideoLecture(String title, int year, int durationMinutes, String quality) {
        super(title, year, durationMinutes);
        this.quality = quality;
    }

    @Override
    public double getLicenseCost(int currentYear) {
        int factor = (getAge(currentYear) <= 2) ? 5 : 2;
        return (0.05 * getDurationMinutes()) + factor;
    }

    public void download() {
        System.out.println("Downloading video in " + quality);
    }

    public int getMaxDownloadsPerDay() { return 3; }
}