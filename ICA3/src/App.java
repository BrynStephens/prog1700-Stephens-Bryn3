import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;

// Before you start: download menu.csv from Brightspace and drag it into the
// folder you have open in VS Code. Parts 4 and 6 use it.

// Every part is worth 4. Your lowest-scoring part is dropped, so ICA3 is
// marked out of 20.

public class App {
    public static void main(String[] args) throws IOException {

        // Scanner setup goes here. Read every input with nextLine.
        Scanner input = new Scanner(System.in);

        // ==================== Part 1: Arrays (4 pts) ====================
        // A player scored 12, 8, 15 and 6 points in four games.
        // - Make an int array with those 4 numbers.
        // - Use a loop to add them up.
        // - Print the total with a label.
        // - Print the average (two decimal places) with a label.
        //
        // Expected output:
        // Total: 41
        // Average: 10.25
        {
            // int total = 0;
            // int[] number = new int[4];
            // int[] playerScore = { 12, 8, 15, 6 };
            // for (int i = 0; i < number.length; i++) {
            // total = total + playerScore[i];
            // }
            // System.out.println("Player scored " + total + " points in four games");
            // System.out.println("Players average score was " + (total * number.length) +
            // "% in four games");
        }

        // ==================== Part 2: Lists (4 pts) ====================
        // - Make a List of Integers.
        // - Keep asking the user for a score until they type -1.
        // Add each score to the list (not the -1).
        // - Print the list and how many scores are in it.
        // - Print the highest score with a label.
        //
        // Example (70, 95, 82, then -1):
        // [70, 95, 82]
        // 3 scores
        // Highest: 95
        {
            ArrayList<String> list = new ArrayList<>();
            String i = "";
            if (i != "-1") {
                System.out.print(list);
            } else {
                System.out.print("enter more numbers");
                i = input.nextLine();
                list.add(i);

            }
        }

        // ==================== Part 3: Writing a CSV File (4 pts) ====================
        // - Use a for loop to ask for 3 items, a name and then a price for each.
        // - Write them to order.csv, starting with the header item,price
        // - Write one row per item, with a comma between the name and price.
        // - Close the file, then print a message saying it was saved.
        //
        // order.csv for the example (Tea 2.50, Muffin 3.25, Bagel 1.75):
        // item,price
        // Tea,2.50
        // Muffin,3.25
        // Bagel,1.75
        {

        }

        // ==================== Part 4: Reading a CSV File (4 pts) ====================
        // - Open menu.csv and skip the header.
        // - Use a loop to read and split every line.
        // - Print each item like the expected output.
        // - Count the items under 500 calories and print the count with a label.
        //
        // Expected output:
        // Burger: $8.99 (650 cal)
        // Salad: $7.50 (320 cal)
        // Fries: $3.25 (410 cal)
        // Soup: $5.75 (250 cal)
        // Wrap: $9.25 (538 cal)
        // Under 500 calories: 3
        {
            // try (Scanner fs )
        }

        // ==================== Part 5: Exceptions (4 pts) ====================
        // Tickets cost $12.50 each.
        // - Ask the user how many tickets they want.
        // - Turn it into an int with Integer.parseInt inside a try.
        // - If that works, print the total cost with a $ and two decimal places.
        // - Catch the NumberFormatException and print a message that shows
        // what they typed.
        //
        // Example (4):
        // Total: $50.00
        // Example (four):
        // four is not a whole number.
        {

        }

        // ==================== Part 6: Putting It Together (4 pts) ====================
        // - Below main, write a method named getAverage.
        // Takes: a list of whole numbers (List<Integer>)
        // Returns: the average of the numbers (double)
        // - It uses a loop to add up the list.
        // - In the { } below, read menu.csv (skip the header) and add each
        // item's calories to a list.
        // - Call getAverage with the list and print the result with a label.
        //
        // Expected output:
        // Average calories: 433.6
        {

        }

        // Close your Scanner here.
    }
}

// ==================== Your method goes here (Part 6) ====================
