public class JazzComposition extends MusicalComposition {
    private String leadInstrument;
    private boolean hasImprovisation;
    private String jazzSubgenre;

    /**
     * Constructs a new JazzComposition with specified parameters.
     *
     * @param title the title of the composition
     * @param artist the artist or ensemble name
     * @param durationInSeconds the duration in seconds
     * @param leadInstrument the lead instrument
     * @param hasImprovisation whether the piece includes improvisation
     * @param jazzSubgenre the jazz subgenre (e.g., "Bebop", "Cool Jazz", "Fusion")
     * @throws IllegalArgumentException if any validation fails
     */
    public JazzComposition(String title, String artist, int durationInSeconds,
                           String leadInstrument, boolean hasImprovisation, String jazzSubgenre) {
        super(title, artist, durationInSeconds, MusicStyle.JAZZ);
        if (leadInstrument == null || leadInstrument.trim().isEmpty()) {
            throw new IllegalArgumentException("Lead instrument cannot be null or empty");
        }
        if (jazzSubgenre == null || jazzSubgenre.trim().isEmpty()) {
            throw new IllegalArgumentException("Jazz subgenre cannot be null or empty");
        }
        this.leadInstrument = leadInstrument;
        this.hasImprovisation = hasImprovisation;
        this.jazzSubgenre = jazzSubgenre;
    }

    /**
     * Returns the lead instrument.
     *
     * @return the lead instrument name
     */
    public String getLeadInstrument() {
        return leadInstrument;
    }

    /**
     * Sets the lead instrument.
     *
     * @param leadInstrument the new lead instrument
     * @throws IllegalArgumentException if instrument is null or empty
     */
    public void setLeadInstrument(String leadInstrument) {
        if (leadInstrument == null || leadInstrument.trim().isEmpty()) {
            throw new IllegalArgumentException("Lead instrument cannot be null or empty");
        }
        this.leadInstrument = leadInstrument;
    }

    /**
     * Returns whether the composition includes improvisation.
     *
     * @return true if it has improvisation, false otherwise
     */
    public boolean hasImprovisation() {
        return hasImprovisation;
    }

    /**
     * Sets whether the composition includes improvisation.
     *
     * @param hasImprovisation the new improvisation status
     */
    public void setHasImprovisation(boolean hasImprovisation) {
        this.hasImprovisation = hasImprovisation;
    }

    /**
     * Returns the jazz subgenre.
     *
     * @return the jazz subgenre
     */
    public String getJazzSubgenre() {
        return jazzSubgenre;
    }

    /**
     * Sets the jazz subgenre.
     *
     * @param jazzSubgenre the new jazz subgenre
     * @throws IllegalArgumentException if subgenre is null or empty
     */
    public void setJazzSubgenre(String jazzSubgenre) {
        if (jazzSubgenre == null || jazzSubgenre.trim().isEmpty()) {
            throw new IllegalArgumentException("Jazz subgenre cannot be null or empty");
        }
        this.jazzSubgenre = jazzSubgenre;
    }

    /**
     * Returns the composition type.
     *
     * @return "Jazz"
     */
    @Override
    public String getCompositionType() {
        return "Jazz";
    }

    /**
     * Returns a string representation of the jazz composition.
     *
     * @return detailed string representation including jazz-specific information
     */
    @Override
    public String toString() {
        String base = super.toString();
        String improvInfo = hasImprovisation ? " with improv" : "";
        return base + " - " + jazzSubgenre + ", Lead: " + leadInstrument + improvInfo;
    }
}
