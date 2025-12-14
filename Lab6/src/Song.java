public class Song extends MusicalComposition {
    private String vocalist;
    private boolean hasFeaturedArtist;

    /**
     * Constructs a new Song with specified parameters.
     *
     * @param title the title of the song
     * @param artist the main artist name
     * @param durationInSeconds the duration in seconds
     * @param style the musical style
     * @param vocalist the vocalist name
     * @param hasFeaturedArtist whether the song has featured artists
     * @throws IllegalArgumentException if any validation fails
     */
    public Song(String title, String artist, int durationInSeconds, MusicStyle style,
                String vocalist, boolean hasFeaturedArtist) {
        super(title, artist, durationInSeconds, style);
        if (vocalist == null || vocalist.trim().isEmpty()) {
            throw new IllegalArgumentException("Vocalist cannot be null or empty");
        }
        this.vocalist = vocalist;
        this.hasFeaturedArtist = hasFeaturedArtist;
    }

    /**
     * Returns the vocalist name.
     *
     * @return the vocalist name
     */
    public String getVocalist() {
        return vocalist;
    }

    /**
     * Sets the vocalist name.
     *
     * @param vocalist the new vocalist name
     * @throws IllegalArgumentException if vocalist is null or empty
     */
    public void setVocalist(String vocalist) {
        if (vocalist == null || vocalist.trim().isEmpty()) {
            throw new IllegalArgumentException("Vocalist cannot be null or empty");
        }
        this.vocalist = vocalist;
    }

    /**
     * Returns whether the song has featured artists.
     *
     * @return true if the song has featured artists, false otherwise
     */
    public boolean hasFeaturedArtist() {
        return hasFeaturedArtist;
    }

    /**
     * Sets whether the song has featured artists.
     *
     * @param hasFeaturedArtist the new featured artist status
     */
    public void setHasFeaturedArtist(boolean hasFeaturedArtist) {
        this.hasFeaturedArtist = hasFeaturedArtist;
    }

    /**
     * Returns the composition type.
     *
     * @return "Song"
     */
    @Override
    public String getCompositionType() {
        return "Song";
    }

    /**
     * Returns a string representation of the song.
     *
     * @return detailed string representation including vocalist information
     */
    @Override
    public String toString() {
        String base = super.toString();
        String featInfo = hasFeaturedArtist ? " (feat.)" : "";
        return base + " - Vocalist: " + vocalist + featInfo;
    }
}
