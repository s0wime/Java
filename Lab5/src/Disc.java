import java.util.Arrays;
import java.util.Comparator;

public class Disc {
    private static final int DEFAULT_CAPACITY_SECONDS = 4800;
    private static final int MAX_TRACKS = 99;

    private String albumName;
    private MusicalComposition[] compositions;
    private int trackCount;
    private int capacityInSeconds;

    /**
     * Constructs a new empty Disc with the specified album name and default capacity.
     *
     * @param albumName the name of the album
     * @throws IllegalArgumentException if album name is null or empty
     */
    public Disc(String albumName) {
        this(albumName, DEFAULT_CAPACITY_SECONDS);
    }

    /**
     * Constructs a new empty Disc with the specified album name and capacity.
     *
     * @param albumName the name of the album
     * @param capacityInSeconds the disc capacity in seconds
     * @throws IllegalArgumentException if album name is null/empty or capacity is not positive
     */
    public Disc(String albumName, int capacityInSeconds) {
        if (albumName == null || albumName.trim().isEmpty()) {
            throw new IllegalArgumentException("Album name cannot be null or empty");
        }
        if (capacityInSeconds <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.albumName = albumName;
        this.capacityInSeconds = capacityInSeconds;
        this.compositions = new MusicalComposition[MAX_TRACKS];
        this.trackCount = 0;
    }

    /**
     * Returns the album name.
     *
     * @return the album name
     */
    public String getAlbumName() {
        return albumName;
    }

    /**
     * Sets the album name.
     *
     * @param albumName the new album name
     * @throws IllegalArgumentException if album name is null or empty
     */
    public void setAlbumName(String albumName) {
        if (albumName == null || albumName.trim().isEmpty()) {
            throw new IllegalArgumentException("Album name cannot be null or empty");
        }
        this.albumName = albumName;
    }

    /**
     * Returns the number of tracks currently on the disc.
     *
     * @return the track count
     */
    public int getTrackCount() {
        return trackCount;
    }

    /**
     * Returns the disc capacity in seconds.
     *
     * @return the capacity in seconds
     */
    public int getCapacityInSeconds() {
        return capacityInSeconds;
    }

    /**
     * Adds a composition to the disc.
     * This operation is part of "burning" the album to disc.
     *
     * @param composition the composition to add
     * @throws DiscCapacityException if adding would exceed capacity or track limit
     * @throws IllegalArgumentException if composition is null
     */
    public void addComposition(MusicalComposition composition) throws DiscCapacityException {
        if (composition == null) {
            throw new IllegalArgumentException("Composition cannot be null");
        }
        if (trackCount >= MAX_TRACKS) {
            throw new DiscCapacityException(
                    String.format("Cannot add composition: maximum track limit of %d reached", MAX_TRACKS));
        }

        int newTotalDuration = calculateTotalDuration() + composition.getDurationInSeconds();
        if (newTotalDuration > capacityInSeconds) {
            throw new DiscCapacityException(
                    String.format("Cannot add composition '%s': would exceed disc capacity (%d/%d seconds)",
                            composition.getTitle(), newTotalDuration, capacityInSeconds));
        }

        compositions[trackCount] = composition;
        trackCount++;
    }

    /**
     * Removes a composition from the disc by its title.
     *
     * @param title the title of the composition to remove
     * @throws CompositionNotFoundException if no composition with the given title exists
     */
    public void removeComposition(String title) throws CompositionNotFoundException {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }

        int indexToRemove = -1;
        for (int i = 0; i < trackCount; i++) {
            if (compositions[i].getTitle().equalsIgnoreCase(title)) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            throw new CompositionNotFoundException(
                    String.format("Composition with title '%s' not found on disc", title));
        }

        for (int i = indexToRemove; i < trackCount - 1; i++) {
            compositions[i] = compositions[i + 1];
        }
        compositions[trackCount - 1] = null;
        trackCount--;
    }

    /**
     * Calculates the total duration of all compositions on the disc.
     *
     * @return the total duration in seconds
     */
    public int calculateTotalDuration() {
        int totalDuration = 0;
        for (int i = 0; i < trackCount; i++) {
            totalDuration += compositions[i].getDurationInSeconds();
        }
        return totalDuration;
    }

    /**
     * Returns the formatted total duration in HH:MM:SS format.
     *
     * @return formatted duration string
     */
    public String getFormattedTotalDuration() {
        int total = calculateTotalDuration();
        int hours = total / 3600;
        int minutes = (total % 3600) / 60;
        int seconds = total % 60;
        return String.format("%d:%02d:%02d", hours, minutes, seconds);
    }

    /**
     * Returns the remaining capacity in seconds.
     *
     * @return remaining capacity in seconds
     */
    public int getRemainingCapacity() {
        return capacityInSeconds - calculateTotalDuration();
    }

    /**
     * Rearranges (sorts) the compositions on the disc by their musical style.
     * Compositions are sorted alphabetically by style name.
     */
    public void rearrangeByStyle() {
        if (trackCount <= 1) {
            return;
        }

        MusicalComposition[] activeCompositions = Arrays.copyOf(compositions, trackCount);
        Arrays.sort(activeCompositions, new Comparator<MusicalComposition>() {
            @Override
            public int compare(MusicalComposition c1, MusicalComposition c2) {
                int styleComparison = c1.getStyle().compareTo(c2.getStyle());
                if (styleComparison != 0) {
                    return styleComparison;
                }
                return c1.getTitle().compareTo(c2.getTitle());
            }
        });

        System.arraycopy(activeCompositions, 0, compositions, 0, trackCount);
    }

    /**
     * Finds compositions that match the specified track length range.
     *
     * @param minSeconds minimum duration in seconds (inclusive)
     * @param maxSeconds maximum duration in seconds (inclusive)
     * @return array of matching compositions (may be empty but never null)
     * @throws IllegalArgumentException if minSeconds is negative or greater than maxSeconds
     */
    public MusicalComposition[] findCompositionsByDuration(int minSeconds, int maxSeconds) {
        if (minSeconds < 0) {
            throw new IllegalArgumentException("Minimum duration cannot be negative");
        }
        if (minSeconds > maxSeconds) {
            throw new IllegalArgumentException("Minimum duration cannot be greater than maximum duration");
        }

        int matchCount = 0;
        for (int i = 0; i < trackCount; i++) {
            int duration = compositions[i].getDurationInSeconds();
            if (duration >= minSeconds && duration <= maxSeconds) {
                matchCount++;
            }
        }

        MusicalComposition[] matches = new MusicalComposition[matchCount];
        int currentIndex = 0;
        for (int i = 0; i < trackCount; i++) {
            int duration = compositions[i].getDurationInSeconds();
            if (duration >= minSeconds && duration <= maxSeconds) {
                matches[currentIndex++] = compositions[i];
            }
        }

        return matches;
    }

    /**
     * Finds compositions by musical style.
     *
     * @param style the musical style to search for
     * @return array of matching compositions (may be empty but never null)
     * @throws IllegalArgumentException if style is null
     */
    public MusicalComposition[] findCompositionsByStyle(MusicStyle style) {
        if (style == null) {
            throw new IllegalArgumentException("Style cannot be null");
        }

        int matchCount = 0;
        for (int i = 0; i < trackCount; i++) {
            if (compositions[i].getStyle() == style) {
                matchCount++;
            }
        }

        MusicalComposition[] matches = new MusicalComposition[matchCount];
        int currentIndex = 0;
        for (int i = 0; i < trackCount; i++) {
            if (compositions[i].getStyle() == style) {
                matches[currentIndex++] = compositions[i];
            }
        }

        return matches;
    }

    /**
     * Returns a composition at the specified index.
     *
     * @param index the track index (0-based)
     * @return the composition at the specified index
     * @throws IndexOutOfBoundsException if index is invalid
     */
    public MusicalComposition getComposition(int index) {
        if (index < 0 || index >= trackCount) {
            throw new IndexOutOfBoundsException(
                    String.format("Invalid index %d, valid range is 0-%d", index, trackCount - 1));
        }
        return compositions[index];
    }

    /**
     * Returns an array of all compositions on the disc.
     *
     * @return array copy of all compositions
     */
    public MusicalComposition[] getAllCompositions() {
        return Arrays.copyOf(compositions, trackCount);
    }

    /**
     * Burns (finalizes) the album to disc.
     * This method simulates the burning process and displays disc information.
     *
     * @throws DiscCapacityException if the disc is empty
     */
    public void burnToDisc() throws DiscCapacityException {
        if (trackCount == 0) {
            throw new DiscCapacityException("Cannot burn empty disc");
        }

        System.out.println("=".repeat(70));
        System.out.println("BURNING ALBUM TO DISC");
        System.out.println("=".repeat(70));
        System.out.println("Album: " + albumName);
        System.out.println("Total Tracks: " + trackCount);
        System.out.println("Total Duration: " + getFormattedTotalDuration());
        System.out.println("Disc Usage: " + calculateTotalDuration() + "/" + capacityInSeconds + " seconds");
        System.out.println("Remaining Capacity: " + getRemainingCapacity() + " seconds");
        System.out.println("=".repeat(70));
        System.out.println("Burn complete!");
        System.out.println();
    }

    /**
     * Prints the track listing of the disc.
     */
    public void printTrackListing() {
        if (trackCount == 0) {
            System.out.println("Disc is empty.");
            return;
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("ALBUM: " + albumName);
        System.out.println("=".repeat(70));
        for (int i = 0; i < trackCount; i++) {
            System.out.printf("Track %2d: %s%n", i + 1, compositions[i]);
        }
        System.out.println("=".repeat(70));
        System.out.println("Total Duration: " + getFormattedTotalDuration());
        System.out.println("=".repeat(70) + "\n");
    }

    /**
     * Clears all compositions from the disc.
     */
    public void clear() {
        for (int i = 0; i < trackCount; i++) {
            compositions[i] = null;
        }
        trackCount = 0;
    }

    /**
     * Returns whether the disc is empty.
     *
     * @return true if the disc has no compositions, false otherwise
     */
    public boolean isEmpty() {
        return trackCount == 0;
    }

    /**
     * Returns a string representation of the disc.
     *
     * @return string representation including album name and track count
     */
    @Override
    public String toString() {
        return String.format("Disc[Album='%s', Tracks=%d, Duration=%s]",
                albumName, trackCount, getFormattedTotalDuration());
    }
}
