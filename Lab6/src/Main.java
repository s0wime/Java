import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    /**
     * Main method that executes the demonstration of BalancedSet functionality.
     * Demonstrates all three constructors, Set operations, and tree balancing behavior.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("LAB WORK No. 6: BALANCED SET IMPLEMENTATION");
        System.out.println("Generic Set Interface with AVL Tree Internal Structure");
        System.out.println("=".repeat(80));
        System.out.println();

        // Demonstrate Constructor 1: Empty constructor
        demonstrateEmptyConstructor();

        // Demonstrate Constructor 2: Single element constructor
        demonstrateSingleElementConstructor();

        // Demonstrate Constructor 3: Collection constructor
        demonstrateCollectionConstructor();

        // Demonstrate Set operations
        demonstrateSetOperations();

        // Demonstrate tree balancing
        demonstrateTreeBalancing();

        // Demonstrate bulk operations
        demonstrateBulkOperations();

        System.out.println("=".repeat(80));
        System.out.println("DEMONSTRATION COMPLETED SUCCESSFULLY");
        System.out.println("=".repeat(80));
    }

    /**
     * Demonstrates the empty constructor (Constructor 1).
     * Creates an empty set and adds elements to it.
     */
    private static void demonstrateEmptyConstructor() {
        printSectionHeader("Constructor 1: Empty Constructor");

        BalancedSet<Song> emptySet = new BalancedSet<>();
        System.out.println("Created empty BalancedSet");
        System.out.println("Initial size: " + emptySet.size());
        System.out.println("Is empty: " + emptySet.isEmpty());
        System.out.println();

        // Add some songs
        Song song1 = new Song("Bohemian Rhapsody", "Queen", 354, MusicStyle.ROCK, "Freddie Mercury", false);
        Song song2 = new Song("Imagine", "John Lennon", 183, MusicStyle.POP, "John Lennon", false);

        emptySet.add(song1);
        emptySet.add(song2);

        System.out.println("After adding 2 songs:");
        System.out.println("Size: " + emptySet.size());
        System.out.println("Contents: " + emptySet);
        System.out.println();
    }

    /**
     * Demonstrates the single element constructor (Constructor 2).
     * Creates a set with one initial element.
     */
    private static void demonstrateSingleElementConstructor() {
        printSectionHeader("Constructor 2: Single Element Constructor");

        Song initialSong = new Song("Stairway to Heaven", "Led Zeppelin", 482, MusicStyle.ROCK, "Robert Plant", false);
        BalancedSet<Song> singleElementSet = new BalancedSet<>(initialSong);

        System.out.println("Created BalancedSet with single element:");
        System.out.println("Initial size: " + singleElementSet.size());
        System.out.println("Initial element: " + initialSong.getTitle());
        System.out.println("Contains initial element: " + singleElementSet.contains(initialSong));
        System.out.println();

        // Add more elements
        singleElementSet.add(new Song("Hotel California", "Eagles", 391, MusicStyle.ROCK, "Don Henley", false));
        System.out.println("After adding one more song:");
        System.out.println("Size: " + singleElementSet.size());
        System.out.println();
    }

    /**
     * Demonstrates the collection constructor (Constructor 3).
     * Creates a set from an existing collection of elements.
     */
    private static void demonstrateCollectionConstructor() {
        printSectionHeader("Constructor 3: Collection Constructor");

        List<Song> songCollection = new ArrayList<>();
        songCollection.add(new Song("Purple Haze", "Jimi Hendrix", 170, MusicStyle.ROCK, "Jimi Hendrix", false));
        songCollection.add(new Song("Smells Like Teen Spirit", "Nirvana", 301, MusicStyle.ROCK, "Kurt Cobain", false));
        songCollection.add(new Song("Sweet Child O' Mine", "Guns N' Roses", 356, MusicStyle.ROCK, "Axl Rose", false));
        songCollection.add(new Song("Wonderwall", "Oasis", 258, MusicStyle.ROCK, "Liam Gallagher", false));
        songCollection.add(new Song("Come As You Are", "Nirvana", 219, MusicStyle.ROCK, "Kurt Cobain", false));

        System.out.println("Creating BalancedSet from collection of " + songCollection.size() + " songs");

        BalancedSet<Song> collectionSet = new BalancedSet<>(songCollection);

        System.out.println("Set size: " + collectionSet.size());
        System.out.println("Tree height: " + collectionSet.getTreeHeight());
        System.out.println();

        System.out.println("All songs in the set (sorted order):");
        int index = 1;
        for (Song song : collectionSet) {
            System.out.printf("%d. %s by %s (%s)%n", index++, song.getTitle(), song.getArtist(), song.getFormattedDuration());
        }
        System.out.println();
    }

    /**
     * Demonstrates basic Set operations: add, remove, contains, size.
     */
    private static void demonstrateSetOperations() {
        printSectionHeader("Set Operations Demonstration");

        BalancedSet<Song> musicSet = new BalancedSet<>();

        // Initial data
        Song[] initialSongs = {
            new Song("Back In Black", "AC/DC", 255, MusicStyle.ROCK, "Brian Johnson", false),
            new Song("Billie Jean", "Michael Jackson", 294, MusicStyle.POP, "Michael Jackson", false),
            new Song("Every Breath You Take", "The Police", 253, MusicStyle.ROCK, "Sting", false),
            new Song("Like a Rolling Stone", "Bob Dylan", 369, MusicStyle.ROCK, "Bob Dylan", false),
            new Song("What's Going On", "Marvin Gaye", 232, MusicStyle.ROCK, "Marvin Gaye", false)
        };

        System.out.println("Adding songs to the set:");
        for (Song song : initialSongs) {
            boolean added = musicSet.add(song);
            System.out.printf("  Added '%s': %s%n", song.getTitle(), added);
        }
        System.out.println("Total songs in set: " + musicSet.size());
        System.out.println();

        System.out.println("Attempting to add duplicate song:");
        boolean duplicateAdded = musicSet.add(initialSongs[0]);
        System.out.printf("  Added duplicate '%s': %s (Set prevents duplicates)%n", initialSongs[0].getTitle(), duplicateAdded);
        System.out.println("Total songs in set: " + musicSet.size());
        System.out.println();

        System.out.println("Testing contains operation:");
        System.out.printf("  Contains '%s': %s%n", initialSongs[1].getTitle(), musicSet.contains(initialSongs[1]));
        Song nonExistentSong = new Song("Fake Song", "Unknown Artist", 180, MusicStyle.POP, "Nobody", false);
        System.out.printf("  Contains '%s': %s%n", nonExistentSong.getTitle(), musicSet.contains(nonExistentSong));
        System.out.println();

        System.out.println("Removing a song:");
        Song songToRemove = initialSongs[2];
        boolean removed = musicSet.remove(songToRemove);
        System.out.printf("  Removed '%s': %s%n", songToRemove.getTitle(), removed);
        System.out.println("  Size after removal: " + musicSet.size());
        System.out.printf("  Still contains removed song: %s%n", musicSet.contains(songToRemove));
        System.out.println();

        System.out.println("Current set contents:");
        System.out.println(musicSet);
        System.out.println();
    }

    /**
     * Demonstrates the self-balancing nature of the AVL tree.
     */
    private static void demonstrateTreeBalancing() {
        printSectionHeader("AVL Tree Balancing Demonstration");

        BalancedSet<Song> balancedTree = new BalancedSet<>();

        System.out.println("Adding songs in sorted order to demonstrate auto-balancing:");
        System.out.println("(Without balancing, this would create a degenerate tree)");
        System.out.println();

        Song[] sortedSongs = {
            new Song("A Song", "Artist A", 180, MusicStyle.POP, "Vocalist A", false),
            new Song("B Song", "Artist B", 200, MusicStyle.ROCK, "Vocalist B", false),
            new Song("C Song", "Artist C", 220, MusicStyle.JAZZ, "Vocalist C", false),
            new Song("D Song", "Artist D", 240, MusicStyle.POP, "Vocalist D", false),
            new Song("E Song", "Artist E", 260, MusicStyle.ROCK, "Vocalist E", false),
            new Song("F Song", "Artist F", 280, MusicStyle.JAZZ, "Vocalist F", false),
            new Song("G Song", "Artist G", 300, MusicStyle.POP, "Vocalist G", false)
        };

        for (Song song : sortedSongs) {
            balancedTree.add(song);
        }

        System.out.println("Added " + balancedTree.size() + " songs in sorted order");
        System.out.println("Tree height: " + balancedTree.getTreeHeight());
        System.out.println("(Optimal height for " + balancedTree.size() + " nodes is " +
                          (int) Math.ceil(Math.log(balancedTree.size() + 1) / Math.log(2)) + ")");
        System.out.println();

        System.out.println("Tree structure visualization:");
        balancedTree.printTree();
        System.out.println();
    }

    /**
     * Demonstrates bulk operations: addAll, removeAll, retainAll, containsAll.
     */
    private static void demonstrateBulkOperations() {
        printSectionHeader("Bulk Operations Demonstration");

        // Create first set
        BalancedSet<Song> set1 = new BalancedSet<>();
        set1.add(new Song("Song 1", "Artist 1", 180, MusicStyle.ROCK, "Vocalist 1", false));
        set1.add(new Song("Song 2", "Artist 2", 200, MusicStyle.POP, "Vocalist 2", false));
        set1.add(new Song("Song 3", "Artist 3", 220, MusicStyle.JAZZ, "Vocalist 3", false));

        System.out.println("Set 1 initial contents:");
        System.out.println(set1);
        System.out.println("Size: " + set1.size());
        System.out.println();

        List<Song> newSongs = Arrays.asList(
            new Song("Song 4", "Artist 4", 240, MusicStyle.ROCK, "Vocalist 4", false),
            new Song("Song 5", "Artist 5", 260, MusicStyle.POP, "Vocalist 5", false)
        );

        System.out.println("Adding collection of " + newSongs.size() + " songs using addAll:");
        boolean modified = set1.addAll(newSongs);
        System.out.println("Set modified: " + modified);
        System.out.println("New size: " + set1.size());
        System.out.println();

        System.out.println("Testing containsAll:");
        boolean containsAll = set1.containsAll(newSongs);
        System.out.println("Contains all newly added songs: " + containsAll);
        System.out.println();

        System.out.println("Removing collection using removeAll:");
        List<Song> songsToRemove = Arrays.asList(
            new Song("Song 1", "Artist 1", 180, MusicStyle.ROCK, "Vocalist 1", false),
            new Song("Song 2", "Artist 2", 200, MusicStyle.POP, "Vocalist 2", false)
        );
        modified = set1.removeAll(songsToRemove);
        System.out.println("Set modified: " + modified);
        System.out.println("Size after removal: " + set1.size());
        System.out.println("Remaining contents: " + set1);
        System.out.println();

        BalancedSet<Song> set2 = new BalancedSet<>();
        set2.add(new Song("Song 3", "Artist 3", 220, MusicStyle.JAZZ, "Vocalist 3", false));
        set2.add(new Song("Song 4", "Artist 4", 240, MusicStyle.ROCK, "Vocalist 4", false));
        set2.add(new Song("Song 5", "Artist 5", 260, MusicStyle.POP, "Vocalist 5", false));
        set2.add(new Song("Song 6", "Artist 6", 280, MusicStyle.JAZZ, "Vocalist 6", false));

        System.out.println("Set 2 contents:");
        System.out.println(set2);
        System.out.println();

        List<Song> retainList = Arrays.asList(
            new Song("Song 4", "Artist 4", 240, MusicStyle.ROCK, "Vocalist 4", false),
            new Song("Song 5", "Artist 5", 260, MusicStyle.POP, "Vocalist 5", false)
        );

        System.out.println("Retaining only specific songs using retainAll:");
        modified = set2.retainAll(retainList);
        System.out.println("Set modified: " + modified);
        System.out.println("Size after retainAll: " + set2.size());
        System.out.println("Retained contents: " + set2);
        System.out.println();

        System.out.println("Converting set to array:");
        Object[] array = set2.toArray();
        System.out.println("Array length: " + array.length);
        System.out.println("Array contents:");
        for (int i = 0; i < array.length; i++) {
            Song song = (Song) array[i];
            System.out.printf("  [%d] %s%n", i, song.getTitle());
        }
        System.out.println();
    }

    /**
     * Prints a formatted section header.
     *
     * @param title the section title
     */
    private static void printSectionHeader(String title) {
        System.out.println("-".repeat(80));
        System.out.println(title);
        System.out.println("-".repeat(80));
        System.out.println();
    }
}
