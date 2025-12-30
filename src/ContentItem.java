public abstract class ContentItem {
    protected int id;
    protected static int idGen = 1;
    protected String title;
    protected int year;
    protected int durationMinutes;

    public ContentItem(String title, int year, int durationMinutes) {
        this.id = idGen++;
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Invalid title");
        this.title = title;
    }

    public void setYear(int year) {
        if (year < 1990 || year > 2025) throw new IllegalArgumentException("Invalid year");
        this.year = year;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) throw new IllegalArgumentException("Invalid duration");
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }
    public String getTitle() { return title; }
    public int getYear() { return year; }

    public int getAge(int currentYear) { return currentYear - year; }
    public abstract double getLicenseCost(int currentYear);

    @Override
    public String toString() {
        return "ID=" + id + ", Title=" + title + ", Year=" + year + ", Duration=" + durationMinutes;
    }
}