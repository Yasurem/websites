package Practice;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // =============================================================
        // THREAD 1: Console Toolkit (Runs in background)
        // =============================================================
        new Thread(() -> {
            StringToolKit toolKit = new StringToolKit();
            Scanner scan = new Scanner(System.in);
            boolean running = true;

            // Give the GUI a moment to start up before printing the menu
            try { Thread.sleep(500); } catch (InterruptedException e) {}

            while (running) {
                toolKit.showMenu();
                String choice = scan.nextLine();

                switch (choice) {
                    case "1": // String Reversal
                        System.out.print("Enter string to reverse: ");
                        System.out.println("Result: " + toolKit.stringReversal(scan.nextLine()));
                        break;

                    case "2": // Palindrome Checker
                        System.out.print("Enter string to check: ");
                        System.out.println("Result: " + (toolKit.isPalindrome(scan.nextLine()) ? "True" : "False"));
                        break;

                    case "3": // Anagram Checker
                        System.out.print("Enter first string: ");
                        String a1 = scan.nextLine();
                        System.out.print("Enter second string: ");
                        String a2 = scan.nextLine();
                        System.out.println("Result: " + (toolKit.areAnagram(a1, a2) ? "True" : "False"));
                        break;

                    case "4": // Word Count
                        System.out.print("Enter sentence to count words: ");
                        System.out.println("Word Count: " + toolKit.countWords(scan.nextLine()));
                        break;

                    case "5": // Character Count
                        System.out.print("Enter string to count characters: ");
                        System.out.println("Char Count (no spaces): " + toolKit.countChar(scan.nextLine()));
                        break;

                    case "6": // Substring Finder
                        System.out.print("Enter main string: ");
                        String mainStr = scan.nextLine();
                        System.out.print("Enter substring to find: ");
                        String subStr = scan.nextLine();
                        System.out.println("Indices found: " + toolKit.findSubstring(mainStr, subStr));
                        break;

                    case "7": // Lower Case Converter
                        System.out.print("Enter string to lowercase: ");
                        System.out.println("Result: " + toolKit.transformToLowerCase(scan.nextLine()));
                        break;

                    case "8": // Upper Case Converter
                        System.out.print("Enter string to uppercase: ");
                        System.out.println("Result: " + toolKit.transformToUpperCase(scan.nextLine()));
                        break;

                    case "9": // Vowel Remover
                        System.out.print("Enter string to strip vowels: ");
                        System.out.println("Result: " + toolKit.removeVowels(scan.nextLine()));
                        break;

                    case "10": // Consonant Remover
                        System.out.print("Enter string to strip consonants: ");
                        System.out.println("Result: " + toolKit.removeConsonants(scan.nextLine()));
                        break;

                    case "0": // Exit
                        System.out.println("Exiting Console Toolkit... (Close the GUI window to stop the program completely)");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
                System.out.println(); // Prints an empty line for readability
            }
        }).start();


        // =============================================================
        // THREAD 2: GUI (Runs on Event Dispatch Thread)
        // =============================================================
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JM's JFrame");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            // Standard size (1080x1920 is usually too tall for most screens)
            frame.setSize(500, 400); 
            frame.setLayout(new FlowLayout());

            JLabel label = new JLabel("GUI is active!");
            JButton button = new JButton("Copy Text to Label");
            JTextField textField = new JTextField("Type GUI text here...", 20);

            // Add function to button
            button.addActionListener(e -> label.setText(textField.getText()));

            frame.add(textField);
            frame.add(button);
            frame.add(label);

            // Center the window on screen
            frame.setLocationRelativeTo(null); 
            frame.setVisible(true);
        });
    }
}