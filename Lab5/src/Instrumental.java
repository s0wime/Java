public class Instrumental extends MusicalComposition {
    private String mainInstrument;
    private boolean isSolo;

    /**
     * Constructs a new Instrumental composition with specified parameters.
     *
     * @param title the title of the composition
     * @param artist the artist or band name
     * @param durationInSeconds the duration in seconds
     * @param style the musical style
     * @param mainInstrument the primary instrument featured
     * @param isSolo whether it's a solo performance
     * @throws IllegalArgumentException if any validation fails
     */
    public Instrumental(String title, String artist, int durationInSeconds, MusicStyle style,
                        String mainInstrument, boolean isSolo) {
        super(title, artist, durationInSeconds, style);
        if (mainInstrument == null || mainInstrument.trim().isEmpty()) {
            throw new IllegalArgumentException("Main instrument cannot be null or empty");
        }
        this.mainInstrument = mainInstrument;
        this.isSolo = isSolo;
    }

    /**
     * Returns the main instrument.
     *
     * @return the main instrument name
     */
    public String getMainInstrument() {
        return mainInstrument;
    }

    /**
     * Sets the main instrument.
     *
     * @param mainInstrument the new main instrument
     * @throws IllegalArgumentException if instrument is null or empty
     */
    public void setMainInstrument(String mainInstrument) {
        if (mainInstrument == null || mainInstrument.trim().isEmpty()) {
            throw new IllegalArgumentException("Main instrument cannot be null or empty");
        }
        this.mainInstrument = mainInstrument;
    }

    /**
     * Returns whether this is a solo performance.
     *
     * @return true if solo, false otherwise
     */
    public boolean isSolo() {
        return isSolo;
    }

    /**
     * Sets whether this is a solo performance.
     *
     * @param solo the new solo status
     */
    public void setSolo(boolean solo) {
        isSolo = solo;
    }

    /**
     * Returns the composition type.
     *
     * @return "Instrumental"
     */
    @Override
    public String getCompositionType() {
        return "Instrumental";
    }

    /**
     * Returns a string representation of the instrumental.
     *
     * @return detailed string representation including instrument information
     */
    @Override
    public String toString() {
        String base = super.toString();
        String soloInfo = isSolo ? "Solo " : "";
        return base + " - " + soloInfo + mainInstrument;
    }
}
