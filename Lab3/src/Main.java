import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        SportsEquipment basketball = new SportsEquipment("Basketball", "Nike", 0.62, 29.99, 15);
        SportsEquipment football = new SportsEquipment("Football", "Adidas", 0.43, 39.99, 10);
        SportsEquipment tennisRacket = new SportsEquipment("Tennis Racket", "Wilson", 0.30, 89.99, 5);
        SportsEquipment soccerBall = new SportsEquipment("Soccer Ball", "Puma", 0.45, 29.99, 20);
        SportsEquipment volleyball = new SportsEquipment("Volleyball", "Mikasa", 0.27, 29.99, 12);
        SportsEquipment yogaMat = new SportsEquipment("Yoga Mat", "Manduka", 1.20, 49.99, 8);

        SportsEquipment[] equipmentArray = {
                basketball,
                football,
                tennisRacket,
                soccerBall,
                volleyball,
                yogaMat
        };

        System.out.println("Original array:");
        printArray(equipmentArray);

        Comparator<SportsEquipment> priceAndQuantityComparator = new Comparator<SportsEquipment>() {
            @Override
            public int compare(SportsEquipment e1, SportsEquipment e2) {
                int priceComparison = Double.compare(e1.getPrice(), e2.getPrice());
                if (priceComparison != 0) {
                    return priceComparison;
                }
                return Integer.compare(e2.getQuantity(), e1.getQuantity());
            }
        };

        Arrays.sort(equipmentArray, priceAndQuantityComparator);

        System.out.println("\nSorted array (price ascending, quantity descending):");
        printArray(equipmentArray);

        SportsEquipment searchItem = new SportsEquipment("Soccer Ball", "Puma", 0.45, 29.99, 20);

        System.out.println("\nSearching for: " + searchItem);

        boolean found = false;
        int foundIndex = -1;

        for (int i = 0; i < equipmentArray.length; i++) {
            if (equipmentArray[i].equals(searchItem)) {
                found = true;
                foundIndex = i;
                break;
            }
        }

        if (found) {
            System.out.println("Object found at index: " + foundIndex);
            System.out.println("Found object: " + equipmentArray[foundIndex]);
        } else {
            System.out.println("Object not found in the array");
        }
    }

    private static void printArray(SportsEquipment[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("[" + i + "] " + array[i]);
        }
    }
}
