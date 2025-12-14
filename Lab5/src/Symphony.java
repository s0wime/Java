public class Symphony extends MusicalComposition {
    private String composer;
    private int movementCount;
    private String orchestraName;

    /**
     * Constructs a new Symphony with specified parameters.
     *
     * @param title the title of the symphony
     * @param composer the composer name
     * @param durationInSeconds the total duration in seconds
     * @param movementCount the number of movements
     * @param orchestraName the orchestra performing
     * @throws IllegalArgumentException if any validation fails
     */
    public Symphony(String title, String composer, int durationInSeconds,
                    int movementCount, String orchestraName) {
        super(title, composer, durationInSeconds, MusicStyle.CLASSICAL);
        if (composer == null || composer.trim().isEmpty()) {
            throw new IllegalArgumentException("Composer cannot be null or empty");
        }
        if (movementCount <= 0) {
            throw new IllegalArgumentException("Movement count must be positive");
        }
        if (orchestraName == null || orchestraName.trim().isEmpty()) {
            throw new IllegalArgumentException("Orchestra name cannot be null or empty");
        }
        this.composer = composer;
        this.movementCount = movementCount;
        this.orchestraName = orchestraName;
    }

    /**
     * Returns the composer name.
     *
     * @return the composer name
     */
    public String getComposer() {
        return composer;
    }

    /**
     * Sets the composer name.
     *
     * @param composer the new composer name
     * @throws IllegalArgumentException if composer is null or empty
     */
    public void setComposer(String composer) {
        if (composer == null || composer.trim().isEmpty()) {
            throw new IllegalArgumentException("Composer cannot be null or empty");
        }
        this.composer = composer;
    }

    /**
     * Returns the number of movements.
     *
     * @return the movement count
     */
    public int getMovementCount() {
        return movementCount;
    }

    /**
     * Sets the number of movements.
     *
     * @param movementCount the new movement count
     * @throws IllegalArgumentException if movement count is not positive
     */
    public void setMovementCount(int movementCount) {
        if (movementCount <= 0) {
            throw new IllegalArgumentException("Movement count must be positive");
        }
        this.movementCount = movementCount;
    }

    /**
     * Returns the orchestra name.
     *
     * @return the orchestra name
     */
    public String getOrchestraName() {
        return orchestraName;
    }

    /**
     * Sets the orchestra name.
     *
     * @param orchestraName the new orchestra name
     * @throws IllegalArgumentException if orchestra name is null or empty
     */
    public void setOrchestraName(String orchestraName) {
        if (orchestraName == null || orchestraName.trim().isEmpty()) {
            throw new IllegalArgumentException("Orchestra name cannot be null or empty");
        }
        this.orchestraName = orchestraName;
    }

    /**
     * Returns the composition type.
     *
     * @return "Symphony"
     */
    @Override
    public String getCompositionType() {
        return "Symphony";
    }

    /**
     * Returns a string representation of the symphony.
     *
     * @return detailed string representation including orchestra and movement information
     */
    @Override
    public String toString() {
        String base = super.toString();
        return base + " - " + movementCount + " movements, " + orchestraName;
    }
}
