// Diego Martinez
// COMP 322 Fall 2026
// Project 3

import java.util.Scanner;

public class Project3 {
    private static Scanner input = new Scanner(System.in);
    private static Block[] table;
    private static int headIndex = -1;

    public static void main(String[] args) {
        System.out.println("Enter the table size:");
        if (!input.hasNextInt()) {
            System.out.println("Invalid input.");
            System.exit(0);
        }

        int tableSize = input.nextInt();
        input.nextLine();
        if (tableSize <= 0) {
            System.out.println("Invalid table size.");
            System.exit(0);
        }

        table = new Block[tableSize];
        for (int i = 0; i < table.length; i++) {
            table[i] = new Block();
        }

        int val = -1;
        while (val != 4) {
            System.out.println();
            System.out.println("1) Print the table and the file");
            System.out.println("2) Add a block to the file");
            System.out.println("3) Remove a block from the file");
            System.out.println("4) Quit the program");
            System.out.println("Enter selection:");
            if (input.hasNextInt()) {
                val = input.nextInt();
            } else {
                val = -1;
            }
            input.nextLine();
            switch(val) {
                case 1:
                    printTableAndFile();
                    break;
                case 2:
                    addBlock();
                    break;
                case 3:
                    removeBlock();
                    break;
                case 4:
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option, try again.");    
            }
        }
    }

    public static void printTableAndFile() {
        System.out.println("Table view:");
        System.out.println("Index\tData\tNext");
        for (int i = 0; i < table.length; i++) {
            System.out.println(
                i + "\t" +
                table[i].getData() + "\t" +
                table[i].getNextIndex()
            );
        }

        System.out.println("File View:");
        System.out.println("Index\tData\tNext");
        int i = headIndex;
        while (i != -1) {
            System.out.println(
                i + "\t" +
                table[i].getData() + "\t" +
                table[i].getNextIndex()
            );
            i = table[i].getNextIndex();
        }
    }

    public static void addBlock() {
        System.out.println("Enter an index for the block to add:");
        if (!input.hasNextInt()) {
            System.out.println("Invalid input.");
            input.nextLine();
            return;
        }

        int i = input.nextInt();
        input.nextLine();
        if (i < 0 || i >= table.length) {
            System.out.println("Invalid block index.");
            return;
        }

        System.out.println("Enter an unsigned integer of data:");
        if (!input.hasNextInt()) {
            System.out.println("Invalid input.");
            input.nextLine();
            return;
        }

        int newData = input.nextInt();
        input.nextLine();
        if (newData < 0) {
            System.out.println("Invalid data.");
            return;
        }

        if (headIndex == -1) {
            headIndex = i;
            table[i].setData(newData);
            System.out.println("Added first block at index " + i + ".");
        } else {
            int j = headIndex;
            while (j != i) {
                if (table[j].getNextIndex() == -1) {
                    table[j].setNextIndex(i);
                    table[i].setData(newData);
                    System.out.println("Added new block at index " + i + ".");
                    return;
                }
                j = table[j].getNextIndex();
            }
            System.out.println("Duplicate block index detected.");
        }
    }

    public static void removeBlock() {
        System.out.println("Enter an index for the block to remove:");
        if (!input.hasNextInt()) {
            System.out.println("Invalid input.");
            input.nextLine();
            return;
        }

        int i = input.nextInt();
        input.nextLine();
        if (i < 0 || i >= table.length) {
            System.out.println("Invalid block index.");
            return;
        }

        if (headIndex == i) {
            int removeIndex = table[i].getNextIndex();
            table[i].setData(0);
            table[i].setNextIndex(-1);
            headIndex = removeIndex;
            System.out.println("Removed the block at head index " + i + ".");
        } else {
            int j = headIndex;
            while (j != -1) {
                if (table[j].getNextIndex() == i) {
                    int removeIndex = table[i].getNextIndex();
                    table[i].setData(0);
                    table[i].setNextIndex(-1);
                    table[j].setNextIndex(removeIndex);
                    System.out.println("Removed the block at index " + i + ".");
                    return;
                }
                j = table[j].getNextIndex();
            }
            System.out.println("Unable to locate the block.");
        }
    }
}
