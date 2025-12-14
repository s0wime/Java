/**
 * Main application class demonstrating the music composition management system.
 * Demonstrates creating compositions, managing a disc, and performing various operations.
 */
public class Main {

    /**
     * Main entry point of the application.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            demonstrateBasicOperations();
            demonstrateExceptionHandling();
            demonstrateSearchOperations();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Demonstrates basic disc operations including creating compositions,
     * adding to disc, burning, calculating duration, and rearranging by style.
     */
    private static void demonstrateBasicOperations() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("MUSIC COMPOSITION MANAGEMENT SYSTEM - DEMONSTRATION");
        System.out.println("=".repeat(70) + "\n");

        try {
            Disc myAlbum = new Disc("Greatest Hits Collection", 5000);

            System.out.println("Creating musical compositions...\n");

            Song song1 = new Song("Bohemian Rhapsody", "Queen", 354, MusicStyle.ROCK,
                    "Freddie Mercury", false);
            Song song2 = new Song("Billie Jean", "Michael Jackson", 294, MusicStyle.POP,
                    "Michael Jackson", false);
            Song song3 = new Song("Lose Yourself", "Eminem", 326, MusicStyle.HIP_HOP,
                    "Eminem", false);

            Instrumental instrumental1 = new Instrumental("Eruption", "Van Halen", 102,
                    MusicStyle.ROCK, "Electric Guitar", true);
            Instrumental instrumental2 = new Instrumental("Classical Gas", "Mason Williams",
                    182, MusicStyle.FOLK, "Acoustic Guitar", true);

            Symphony symphony1 = new Symphony("Symphony No. 5 in C minor", "Ludwig van Beethoven",
                    1980, 4, "Berlin Philharmonic");

            JazzComposition jazz1 = new JazzComposition("Take Five", "Dave Brubeck Quartet",
                    324, "Piano", true, "Cool Jazz");
            JazzComposition jazz2 = new JazzComposition("So What", "Miles Davis", 562,
                    "Trumpet", true, "Modal Jazz");

            System.out.println("Adding compositions to disc...\n");
            myAlbum.addComposition(song1);
            myAlbum.addComposition(instrumental1);
            myAlbum.addComposition(song2);
            myAlbum.addComposition(jazz1);
            myAlbum.addComposition(symphony1);
            myAlbum.addComposition(song3);
            myAlbum.addComposition(instrumental2);
            myAlbum.addComposition(jazz2);

            System.out.println("Successfully added " + myAlbum.getTrackCount() + " tracks.\n");

            System.out.println("Track listing before sorting:");
            myAlbum.printTrackListing();

            System.out.println("\nCalculating total album duration...");
            System.out.println("Total Duration: " + myAlbum.getFormattedTotalDuration());
            System.out.println("Total Duration (seconds): " + myAlbum.calculateTotalDuration());
            System.out.println("Remaining Capacity: " + myAlbum.getRemainingCapacity() + " seconds\n");

            System.out.println("Rearranging compositions by style...\n");
            myAlbum.rearrangeByStyle();

            System.out.println("Track listing after sorting by style:");
            myAlbum.printTrackListing();

            myAlbum.burnToDisc();

        } catch (DiscCapacityException e) {
            System.err.println("Disc capacity error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid argument: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error during basic operations: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Demonstrates exception handling scenarios including capacity limits,
     * invalid data, and composition not found errors.
     */
    private static void demonstrateExceptionHandling() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EXCEPTION HANDLING DEMONSTRATION");
        System.out.println("=".repeat(70) + "\n");

        System.out.println("1. Testing disc capacity limit...");
        try {
            Disc smallDisc = new Disc("Small Album", 300);
            Song longSong = new Song("Epic Song", "Artist", 400, MusicStyle.ROCK,
                    "Vocalist", false);
            smallDisc.addComposition(longSong);
            System.out.println("   ERROR: Should have thrown DiscCapacityException!");
        } catch (DiscCapacityException e) {
            System.out.println("   PASS: Caught expected exception - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("   FAIL: Caught unexpected exception - " + e.getMessage());
        }

        System.out.println("\n2. Testing invalid composition data...");
        try {
            Song invalidSong = new Song("", "Artist", 200, MusicStyle.POP, "Vocalist", false);
            System.out.println("   ERROR: Should have thrown IllegalArgumentException!");
        } catch (IllegalArgumentException e) {
            System.out.println("   PASS: Caught expected exception - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("   FAIL: Caught unexpected exception - " + e.getMessage());
        }

        System.out.println("\n3. Testing negative duration...");
        try {
            Instrumental invalidInst = new Instrumental("Test", "Artist", -100,
                    MusicStyle.JAZZ, "Piano", true);
            System.out.println("   ERROR: Should have thrown IllegalArgumentException!");
        } catch (IllegalArgumentException e) {
            System.out.println("   PASS: Caught expected exception - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("   FAIL: Caught unexpected exception - " + e.getMessage());
        }

        System.out.println("\n4. Testing composition removal (not found)...");
        try {
            Disc disc = new Disc("Test Album");
            disc.removeComposition("Nonexistent Track");
            System.out.println("   ERROR: Should have thrown CompositionNotFoundException!");
        } catch (CompositionNotFoundException e) {
            System.out.println("   PASS: Caught expected exception - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("   FAIL: Caught unexpected exception - " + e.getMessage());
        }

        System.out.println("\n5. Testing burning empty disc...");
        try {
            Disc emptyDisc = new Disc("Empty Album");
            emptyDisc.burnToDisc();
            System.out.println("   ERROR: Should have thrown DiscCapacityException!");
        } catch (DiscCapacityException e) {
            System.out.println("   PASS: Caught expected exception - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("   FAIL: Caught unexpected exception - " + e.getMessage());
        }

        System.out.println("\n6. Testing null composition addition...");
        try {
            Disc disc = new Disc("Test Album");
            disc.addComposition(null);
            System.out.println("   ERROR: Should have thrown IllegalArgumentException!");
        } catch (IllegalArgumentException e) {
            System.out.println("   PASS: Caught expected exception - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("   FAIL: Caught unexpected exception - " + e.getMessage());
        }

        System.out.println();
    }

    /**
     * Demonstrates searching for compositions by duration range and style.
     */
    private static void demonstrateSearchOperations() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SEARCH OPERATIONS DEMONSTRATION");
        System.out.println("=".repeat(70) + "\n");

        try {
            Disc searchDisc = new Disc("Search Demo Album");

            searchDisc.addComposition(new Song("Short Song", "Artist A", 180,
                    MusicStyle.POP, "Vocalist", false));
            searchDisc.addComposition(new Song("Medium Song", "Artist B", 240,
                    MusicStyle.ROCK, "Vocalist", false));
            searchDisc.addComposition(new Song("Long Song", "Artist C", 420,
                    MusicStyle.ROCK, "Vocalist", false));
            searchDisc.addComposition(new Instrumental("Quick Instrumental", "Artist D",
                    120, MusicStyle.JAZZ, "Saxophone", true));
            searchDisc.addComposition(new JazzComposition("Jazz Standard", "Artist E",
                    300, "Piano", true, "Bebop"));

            System.out.println("Album contents:");
            searchDisc.printTrackListing();

            System.out.println("\nSearching for compositions between 3:00 and 5:00 (180-300 seconds)...");
            MusicalComposition[] mediumTracks = searchDisc.findCompositionsByDuration(180, 300);
            System.out.println("Found " + mediumTracks.length + " matching compositions:");
            for (int i = 0; i < mediumTracks.length; i++) {
                System.out.println("  " + (i + 1) + ". " + mediumTracks[i]);
            }

            System.out.println("\nSearching for compositions longer than 5:00 (300+ seconds)...");
            MusicalComposition[] longTracks = searchDisc.findCompositionsByDuration(300, Integer.MAX_VALUE);
            System.out.println("Found " + longTracks.length + " matching compositions:");
            for (int i = 0; i < longTracks.length; i++) {
                System.out.println("  " + (i + 1) + ". " + longTracks[i]);
            }

            System.out.println("\nSearching for ROCK compositions...");
            MusicalComposition[] rockTracks = searchDisc.findCompositionsByStyle(MusicStyle.ROCK);
            System.out.println("Found " + rockTracks.length + " ROCK compositions:");
            for (int i = 0; i < rockTracks.length; i++) {
                System.out.println("  " + (i + 1) + ". " + rockTracks[i]);
            }

            System.out.println("\nSearching for JAZZ compositions...");
            MusicalComposition[] jazzTracks = searchDisc.findCompositionsByStyle(MusicStyle.JAZZ);
            System.out.println("Found " + jazzTracks.length + " JAZZ compositions:");
            for (int i = 0; i < jazzTracks.length; i++) {
                System.out.println("  " + (i + 1) + ". " + jazzTracks[i]);
            }

            System.out.println("\nTesting invalid duration range...");
            try {
                searchDisc.findCompositionsByDuration(500, 200);
                System.out.println("ERROR: Should have thrown IllegalArgumentException!");
            } catch (IllegalArgumentException e) {
                System.out.println("PASS: Caught expected exception - " + e.getMessage());
            }

        } catch (DiscCapacityException e) {
            System.err.println("Disc capacity error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error during search operations: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRATION COMPLETE");
        System.out.println("=".repeat(70) + "\n");
    }
}
