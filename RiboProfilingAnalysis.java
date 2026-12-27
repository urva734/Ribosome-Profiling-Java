import java.util.Scanner;
import java.util.Arrays;

public class RiboProfilingAnalysis {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Ribosome Profiling: Sequence-Based Simulation ===\n");

        // 1. Get mRNA sequence
        System.out.print("Enter mRNA Sequence: ");
        String mRNASequence = sc.nextLine().toUpperCase();

        if (!mRNASequence.matches("[AUCG]+")) {
            System.out.println("Error: mRNA sequence must only contain A, U, C, G");
            sc.close();
            return;
        }

        // 2. Get ribosome positions
        System.out.print("Enter ribosome positions separated by spaces: ");
        String[] posStrings = sc.nextLine().split(" ");
        int[] positions = new int[posStrings.length];
        for (int i = 0; i < posStrings.length; i++) {
            positions[i] = Integer.parseInt(posStrings[i]);
        }

        // 3. Create data object and run
        RibosomeProfilingData data = new RibosomeProfilingData(mRNASequence);
        data.calculateRibosomeDensity(positions);
        data.printSequence();
        data.visualizeRibosomeDensity();
        data.printDensityArray();
        
        sc.close();
    }
}

// Helper class - inside the same file
class RibosomeProfilingData {
    private final String mRNA;
    private final int[] density;

    RibosomeProfilingData(String sequence) {
        this.mRNA = sequence;
        this.density = new int[sequence.length()];
    }

    void calculateRibosomeDensity(int[] positions) {
        System.out.println("\nCalculating ribosome density...");
        for (int pos : positions) {
            if (pos >= 0 && pos < density.length) {
                density[pos]++;
                System.out.println("Ribosome added at position: " + pos);
            } else {
                System.out.println("Invalid position skipped: " + pos);
            }
        }
    }

    void visualizeRibosomeDensity() {
        System.out.println("\n--- Ribosome Density Visualization ---");
        for (int i = 0; i < density.length; i++) {
            if (density[i] > 0) {
                String bar = "*".repeat(density[i]);
                System.out.printf("Position %2d (%c): %d ribosome(s) %s%n", i, mRNA.charAt(i), density[i], bar);
            }
        }
        System.out.println("--------------------------------------\n");
    }

    void printSequence() {
        System.out.println("mRNA Sequence with positions:");
        for (int i = 0; i < mRNA.length(); i++) {
            System.out.printf("%2d:%c ", i, mRNA.charAt(i));
        }
        System.out.println("\n");
    }

    void printDensityArray() {
        System.out.print("Final Density Array: ");
        System.out.println(Arrays.toString(density));
        System.out.println();
    }
}
