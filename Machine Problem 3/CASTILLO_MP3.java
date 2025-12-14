/* Create a Java program that serves as a toolkit for string manipulation. 
    The toolkit should include a set of functions that perform various operations on strings. 
    Each method should focus on a specific aspect of string manipulation, 
    utilizing relevant Java string methods.
*/

import java.util.*;

// Classes
class StringToolKit {

    // Class's private scanner
    private Scanner scanner;

    // String variables
    String firstString;
    String secondString;

    // Constructor class
    StringToolKit(Scanner scanner){
        this.scanner = scanner;
    }

// Prompt user for string inputs
    // Prompt user with default prompt message
    void promptString() {

        // Print prompt message
        // then wait for user input
        System.out.print("| Enter a string: ");
        this.firstString = scanner.nextLine();
    }

    // Prompt user with custom prompt message
    void promptString(String promptMessage) {

        // Print custom prompt message
        // then wait for user input
        System.out.print(promptMessage);
        this.firstString = scanner.nextLine();
    }

    // Prompt user for two strings
    void promptTwoStrings(String promptMessage, String firstLabel, String secondLabel) {
        
        // Print Prompt Message
        System.out.println(promptMessage);

        // Prompt for string 1
        System.out.print(firstLabel);
        this.firstString = scanner.nextLine();

        // Prompt for String 2
        System.out.print(secondLabel);
        this.secondString = scanner.nextLine();
    }

// 1. String Reversal
    String stringReversal(String firstString) {

        // If no input was found
        if (firstString.trim().isEmpty()) {
            return "| String is empty.";
        }

        // Initialize an empty string
        String reversedString = "";

        // Start from the last letter of the given string, 
        // then input letters one-by-one
        for (int i = firstString.length() - 1; i >= 0; i--) {
            reversedString += firstString.charAt(i);
        }

        // Return result 
        return reversedString;
    }

// 2. Palindrome Checker
    boolean isPalindrome(String firstString) {

        // If input is null
        if (firstString.trim().isEmpty()) {
            return false;
        }

        // Make sure this works for uppercase letters and lowercase letters
        String userInput = firstString.replaceAll("\\s+", "").toLowerCase();

        // If the letter where i is, is not equal to the letter at the length of firstString - i, 
        // the string is not a palindrome.
        for (int i = 0; i < userInput.length()/2; i++) {
            if (userInput.charAt(i) != userInput.charAt((userInput.length() - 1) - i)) {
                return false;
            }
        }

        // Return true if all letters from both sides are the same
        return true;
    }

// 3. Anagram Checker
    boolean areAnagram(String firstString, String secondString) {

        // Make sure this works for uppercase letters and lowercase letters
        firstString = firstString.replaceAll("\\s+", "").toLowerCase();
        secondString = secondString.replaceAll("\\s+", "").toLowerCase();

        // Unequal string lengths cannot be an anagram
        if (firstString.length() != secondString.length()) {
            return false;
        }

        // Convert second string into a character array
        char[] characters = secondString.toCharArray();

        // If the first string contains the second string
        // the string is an anagram
        for (int i = 0; i < firstString.length(); i++) {
            boolean foundMatch = false;

            for (int j = 0; j < characters.length; j++) {
                if(characters[j] == firstString.charAt(i)) {
                    characters[j] = '-';            // Remove finished letter
                    foundMatch = true;
                    break;
                }
            }

            // If match is becomes false least once, 
            // the two strings aren't anagrams
            if (!foundMatch) {
                return false;
            }
        }

        // Return true if the first string does contain the letters of the second string
        return true;
    }

// 4. Word Count: Implement a function that counts the number of words in a given string. 
    int countWords(String firstString) {

        int wordCount = 0;

        // If firstString is empty, word count is 0
        if (firstString.trim().isEmpty()) {
            return wordCount;
        }

        // Remove trailing/leading whitespaces
        firstString = firstString.trim();
        if (firstString.isEmpty()) {
            return wordCount;
        }

        // Split the characters separated by any whitespace
        String[] words = firstString.split("\\s+");
        wordCount = words.length;        // wordCount would be the number of content of this array

        // Return wordCount
        return wordCount;
    }

// 5. Character Count: Implement a method that counts the total number of characters in the firstString (excluding spaces).
    int countChar(String firstString) {

        // Initialize character counter
        int characterCount = 0;

        // Traverse through the text, add characters and skip whitespaces
        for (int i = 0; i < firstString.length(); i++) {
            // If the character at index i is a whitespace, skip
            if (firstString.charAt(i) != ' ') {
                characterCount++;
            }
        }

        // Return characterCount
        return characterCount;
    }

// 6. Substring Finder: Implement a method that finds all occurrences of a specified substring in a given string.
    String findSubstring(String firstString, String secondString) {

        // If any of the inputs are null
        if (firstString == null || secondString == null || secondString.isEmpty()) {
            return "| No substring provided.";
        }

        String result = "| Found at indices: ";

        // Store index of second string
        int index = firstString.indexOf(secondString);
        boolean found = false;

        // Traverse the first string and look for the second string
        while (index != -1) {
            found = true;
            result += index + " ";
            index = firstString.indexOf(secondString, index + 1);
        }

        // If substring was not found in the text, 
        // then return "Substring not found"
        if (!found) {
            return "| Substring not found.";
        }

        return result.trim();
    }

// 7.     Lower Case Converter: Implement a method that converts a given string to lowercase.
    String transformToLowerCase(String firstString) {
        return firstString.toLowerCase();
    }

// 8.     Upper Case Converter: Implement a method that converts a given string to uppercase.
    String transformToUpperCase(String firstString) {
        return firstString.toUpperCase();
    }

// 9.     Vowel Remover: Implement a method that removes all vowels from a given string.
    String removeVowels(String firstString) {
        // Return all consonants
        return firstString.replaceAll("[aeiouAEIOU]", "");
    }

// 10.  Consonant Remover: Implement a function that removes all consonant from a given string.
    String removeConsonants(String firstString) {

        // If text is empty, return empty;
        if (firstString == null) {
            return "";
        }

        // Return allcharacters except vowels
        return firstString.replaceAll("(?i)[b-df-hj-np-tv-z]", "");
    }

    // String Tool Kit Menu
    void showMenu() {
        System.out.println("| -------------------------------");
        System.out.println("| Hello! What can I do for you?");
        System.out.print("| -------------------------------");
        System.out.print("\n| 1 - String Reversal" +
                           "\n| 2 - Palindrome Checker" +
                           "\n| 3 - Anagram Checker" +
                           "\n| 4 - Word Count" +
                           "\n| 5 - Character Count" +
                           "\n| 6 - Substring Finder" + 
                           "\n| 7 - Lower Case Converter" +
                           "\n| 8 - Upper Case Converter" +
                           "\n| 9 - Vowel Remover" +
                           "\n| 10 - Consonant Remover" +
                           "\n| 0 - Exit Program." +
                           "\n| ----------------------------" +
                           "\n| Answer: "
        );
    }
}

public class CASTILLO_MP3 {
    public static void main(String[] args) {
        // Initialize scanner
        Scanner scanner = new Scanner(System.in);

        // Initialize StringToolKit object then input scanner
        StringToolKit stringEditor = new StringToolKit(scanner);
        
        // Initialize menu input-related variables
        String userResponse;
        int userChoice;

        // Continuous loop
        while(true) {

            // Show menu and ask user for choice
            stringEditor.showMenu();
            userResponse = scanner.nextLine().trim();

            // If user's input is empty/not an integer value,
            // user response is invalid and will be renamed to 11
            if (userResponse.isEmpty() || !userResponse.matches("\\d+")) {
                userResponse = "11";           
            }

            // Convert user's response to an actual integer
            userChoice = Integer.valueOf(userResponse);

            System.out.println("| ----------------------------"); // Formatting purposes

            // Enter switch case
            switch (userChoice) {
                case 0:
                    // Exit program
                    System.out.println("| Program exited succesfully.");
                    System.out.println("| ----------------------------");
                    scanner.close();
                    return;

                case 1: 
                    // String reversal
                    String promptMessage = "| Enter a string to reverse: ";
                    stringEditor.promptString(promptMessage);
                    System.out.println("| Result: " + stringEditor.stringReversal(stringEditor.firstString));
                    break;

                case 2:
                    // Palindrome checker
                    stringEditor.promptString();
                    boolean pal = stringEditor.isPalindrome(stringEditor.firstString);
                    if (stringEditor.firstString.trim().isEmpty()) {
                        System.out.println("| String is null.");
                    } else if (pal) {
                        System.out.println("| String is a palindrome.");
                    } else {
                        System.out.println("| String is not a palindrome.");
                    }
                    break;

                case 3:
                    // Anagram checker
                    stringEditor.promptTwoStrings("| Anagram Checker ", "| String 1: ", "| String 2: ");
                    boolean anag = stringEditor.areAnagram(stringEditor.firstString, stringEditor.secondString);
                    if (anag) {
                        System.out.println("| Anagram Found!");
                    } else {
                        System.out.println("| ERROR: Anagram Not Found!");
                    }
                    break;

                case 4:
                    // Word counter
                    stringEditor.promptString("| Enter string for word count: ");
                    System.out.println("| Word Count: " + stringEditor.countWords(stringEditor.firstString));
                    break;

                case 5:
                    // Character counter
                    stringEditor.promptString();
                    System.out.println("| Character Count: " + stringEditor.countChar(stringEditor.firstString));
                    break;

                case 6: 
                    // Substring finder
                    stringEditor.promptTwoStrings("| Substring Finder: ", "| Text: ", "| Find: ");
                    System.out.println("| Substring index: " + stringEditor.findSubstring(stringEditor.firstString, stringEditor.secondString));
                    break;

                case 7:
                    // Lowercase converter
                    stringEditor.promptString("| Transform to lowercase: ");
                    System.out.println("| Result: " + stringEditor.transformToLowerCase(stringEditor.firstString));
                    break;

                case 8:
                    // Uppercase converter
                    stringEditor.promptString("| Transform to UPPERCASE: ");
                    System.out.println("| Result: " + stringEditor.transformToUpperCase(stringEditor.firstString));
                    break;

                case 9:
                    // Vowel remover
                    stringEditor.promptString("| Enter a string for vowel removal: ");
                    System.out.println("| Result: " + stringEditor.removeVowels(stringEditor.firstString));
                    break;

                case 10:
                    // Consonant remover
                    stringEditor.promptString("| Enter a string for consonant removal: ");
                    System.out.println("| Result: " + stringEditor.removeConsonants(stringEditor.firstString));
                    break;

                default:
                    // Error message
                    System.out.println("| Improper Input!");
                    break;
            }
        }
    }
}