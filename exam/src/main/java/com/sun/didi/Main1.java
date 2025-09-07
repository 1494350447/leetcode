package com.sun.didi;

import java.util.Scanner;

/**
 * Main class for the Didi robot problem in ACM format.
 */
public class Main1 {

    public static void main(String[] args) {
        // Use Scanner to read from standard input (STDIN)
        Scanner scanner = new Scanner(System.in);

        // Read the single line of instruction string
        String instructions = scanner.nextLine();

        // Initialize counters for each direction
        int countU = 0;
        int countD = 0;
        int countL = 0;
        int countR = 0;

        // Iterate through the input string to count each type of move
        for (char move : instructions.toCharArray()) {
            switch (move) {
                case 'U':
                    countU++;
                    break;
                case 'D':
                    countD++;
                    break;
                case 'L':
                    countL++;
                    break;
                case 'R':
                    countR++;
                    break;
            }
        }

        // Calculate the net displacement on the horizontal (x) and vertical (y) axes
        // dx > 0 means net movement to the Right
        // dy > 0 means net movement Up
        int dx = countR - countL;
        int dy = countU - countD;

        // The problem guarantees that the length of the string is even.
        // This implies that dx and dy must have the same parity (both even or both odd).
        // Let's analyze the number of modifications needed:
        // - If dx and dy are both even, we can fix each axis independently.
        //   For the x-axis, changing an 'R' to an 'L' (or vice versa) reduces |dx| by 2.
        //   So, we need |dx|/2 modifications for the x-axis and |dy|/2 for the y-axis.
        //   Total: |dx|/2 + |dy|/2 = (|dx| + |dy|) / 2.
        // - If dx and dy are both odd, we must perform at least one "cross-axis" modification.
        //   For example, changing an 'R' to a 'U'. This changes dx by -1 and dy by +1,
        //   making both new displacements even.
        //   The cost is 1 (for the cross-axis change) + (|dx|-1)/2 + (|dy|-1)/2,
        //   which simplifies to (2 + |dx| - 1 + |dy| - 1) / 2 = (|dx| + |dy|) / 2.
        //
        // In both cases, the formula is the same.
        int minModifications = (Math.abs(dx) + Math.abs(dy)) / 2;

        // Print the result to standard output (STDOUT)
        System.out.println(minModifications);

        // Close the scanner
        scanner.close();
    }
}