public abstract class MusicalComposition implements Comparable<MusicalComposition> {
    private String title;
    private String artist;
    private int durationInSeconds;
    private MusicStyle style;

    /**
     * Constructs a new MusicalComposition with specified parameters.
     *
     * @param title the title of the composition
     * @param artist the artist or composer name
     * @param durationInSeconds the duration in seconds (must be positive)
     * @param style the musical style/genre
     * @throws IllegalArgumentException if title is null or empty, artist is null or empty,
     *                                  or duration is not positive
     */
    public MusicalComposition(String title, String artist, int durationInSeconds, MusicStyle style) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        if (artist == null || artist.trim().isEmpty()) {
            throw new IllegalArgumentException("Artist cannot be null or empty");
        }
        if (durationInSeconds <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        if (style == null) {
            throw new IllegalArgumentException("Style cannot be null");
        }

        this.title = title;
        this.artist = artist;
        this.durationInSeconds = durationInSeconds;
        this.style = style;
    }

    /**
     * Returns the title of the composition.
     *
     * @return the composition title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the composition.
     *
     * @param title the new title
     * @throws IllegalArgumentException if title is null or empty
     */
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        this.title = title;
    }

    /**
     * Returns the artist name.
     *
     * @return the artist name
     */
    public String getArtist() {
        return artist;
    }

    /**
     * Sets the artist name.
     *
     * @param artist the new artist name
     * @throws IllegalArgumentException if artist is null or empty
     */
    public void setArtist(String artist) {
        if (artist == null || artist.trim().isEmpty()) {
            throw new IllegalArgumentException("Artist cannot be null or empty");
        }
        this.artist = artist;
    }

    /**
     * Returns the duration in seconds.
     *
     * @return the duration in seconds
     */
    public int getDurationInSeconds() {
        return durationInSeconds;
    }

    /**
     * Sets the duration in seconds.
     *
     * @param durationInSeconds the new duration
     * @throws IllegalArgumentException if duration is not positive
     */
    public void setDurationInSeconds(int durationInSeconds) {
        if (durationInSeconds <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.durationInSeconds = durationInSeconds;
    }

    /**
     * Returns the musical style.
     *
     * @return the musical style
     */
    public MusicStyle getStyle() {
        return style;
    }

    /**
     * Sets the musical style.
     *
     * @param style the new musical style
     * @throws IllegalArgumentException if style is null
     */
    public void setStyle(MusicStyle style) {
        if (style == null) {
            throw new IllegalArgumentException("Style cannot be null");
        }
        this.style = style;
    }

    /**
     * Returns a formatted string representation of the duration in MM:SS format.
     *
     * @return formatted duration string
     */
    public String getFormattedDuration() {
        int minutes = durationInSeconds / 60;
        int seconds = durationInSeconds % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    /**
     * Abstract method to get the type of composition.
     * Must be implemented by all subclasses.
     *
     * @return the type of composition
     */
    public abstract String getCompositionType();

    /**
     * Returns a string representation of the musical composition.
     *
     * @return string representation including type, title, artist, duration, and style
     */
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s) [%s]",
                getCompositionType(), title, artist, getFormattedDuration(), style);
    }

    /**
     * Compares this composition with another object for equality.
     *
     * @param obj the object to compare with
     * @return true if the compositions are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MusicalComposition that = (MusicalComposition) obj;
        return durationInSeconds == that.durationInSeconds &&
                title.equals(that.title) &&
                artist.equals(that.artist) &&
                style == that.style;
    }

    /**
     * Returns a hash code value for the composition.
     *
     * @return hash code value
     */
    @Override
    public int hashCode() {
        int result = title.hashCode();
        result = 31 * result + artist.hashCode();
        result = 31 * result + durationInSeconds;
        result = 31 * result + style.hashCode();
        return result;
    }

    /**
     * Compares this composition with another composition for ordering.
     * Compositions are compared first by title, then by artist name if titles are equal.
     *
     * @param other the composition to be compared
     * @return a negative integer, zero, or a positive integer as this composition
     *         is less than, equal to, or greater than the specified composition
     */
    @Override
    public int compareTo(MusicalComposition other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare to null");
        }

        int titleComparison = this.title.compareTo(other.title);
        if (titleComparison != 0) {
            return titleComparison;
        }

        return this.artist.compareTo(other.artist);
    }
}
