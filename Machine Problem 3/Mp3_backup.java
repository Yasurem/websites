/* 
    Create a Java program that serves as a toolkit for string manipulation. 
    The toolkit should include a set of functions that perform various operations on strings. 
    Each method should focus on a specific aspect of string manipulation, 
    utilizing relevant Java string methods.
*/

import java.util.*;

// Classes
class StringToolKit {
    private Scanner scanner;

    String firstString;
    String secondString;

    StringToolKit(Scanner scanner){
        this.scanner = scanner;
    }

// Prompt user for string inputs
    void promptString() {
        System.out.print("| Enter a string: ");
        this.firstString = scanner.nextLine();
    }

    void promptString(String promptMessage) {

        System.out.print(promptMessage);
        this.firstString = scanner.nextLine();
    }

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
    String reverseString(String promptMessage) {
        // Prompt user
        promptString(promptMessage);

        // If no input was found
        if (firstString.trim().isEmpty()) {
            return "| String is empty.";
        }

        // Initialize an empty string
        String reversedString = "";

        // Start from the last letter of the given string, 
        // then input letters one-by-one
        for (int i = this.firstString.length() - 1; i >= 0; i--) {
            reversedString += this.firstString.charAt(i);
        }

        // Return result 
        return reversedString;
    }

// 2. Palindrome Checker
    boolean isPalindrome() {

        // Prompt user
        promptString();

        // If input is null
        if (firstString.trim().isEmpty()) {
            return false;
        }

        // Make sure this works for uppercase letters and lower case letters
        String userInput = firstString.replaceAll("\\s+", "").toLowerCase();

        // If the letter where i is is not equal to the letter at the length of firstString - i, 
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
    boolean areAnagram(String promptMessage, String firstLabel, String secondLabel) {

        // Prompt user
        promptTwoStrings(promptMessage, firstLabel, secondLabel);

        // Make sure this works for uppercase letters and lower case letters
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
    int countWords(String promptMessage) {

        // Prompt user
        promptString(promptMessage);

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
    int countChar() {
        // Prompt user
        promptString();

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
    String findSubstring(String promptMessage, String firstLabel, String secondLabel) {
        promptTwoStrings(promptMessage, firstLabel, secondLabel);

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
    String transformToLowerCase(String promptMessage) {
        promptString(promptMessage);
        return firstString.toLowerCase();
    }

// 8.     Upper Case Converter: Implement a method that converts a given string to uppercase.
    String transformToUpperCase(String promptMessage) {
        promptString(promptMessage);
        return firstString.toUpperCase();
    }

// 9.     Vowel Remover: Implement a method that removes all vowels from a given string.
    String removeVowels(String promptMessage) {
        // Prompt user for a string
        promptString(promptMessage);

        // Return all consonants
        return firstString.replaceAll("[aeiouAEIOU]", "");
    }

// 10.  Consonant Remover: Implement a function that removes all consonant from a given string.
    String removeConsonants(String promptMessage) {

        // Prompt user for a string
        promptString(promptMessage);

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

public class Mp3_backup {
    public static void main(String[] args) {
        // Initialize scanner
        Scanner scanner = new Scanner(System.in);

        // Initialize StringToolKit object then input scanner
        StringToolKit stringEditor = new StringToolKit(scanner);
        
        // Initialize menu input-related variables
        String userResponse;
        int userChoice;

        // Prompt user
        while(true) {
            // Show menu and ask user for choice
            stringEditor.showMenu();
            userResponse = scanner.nextLine().trim();
            if (userResponse.isEmpty() || !userResponse.matches("\\d+")) {
                userResponse = "11";           
            }

            userChoice = Integer.valueOf(userResponse);
            System.out.println("| ----------------------------");
            switch (userChoice) {
                case 0:
                    System.out.println("| Program exited succesfully.");
                    System.out.println("| ----------------------------");
                    scanner.close();
                    return;

                case 1: 
                    String promptMessage = "| Enter a string to reverse: ";
                    System.out.println("| Result: " + stringEditor.reverseString(promptMessage));
                    break;

                case 2:
                    boolean pal = stringEditor.isPalindrome();
                    if (stringEditor.firstString.trim().isEmpty()) {
                        System.out.println("| String is null.");
                    } else if (pal) {
                        System.out.println("| String is a palindrome.");
                    } else {
                        System.out.println("| String is not a palindrome.");
                    }
                    break;

                case 3:
                    boolean anag = stringEditor.areAnagram("| Anagram Checker ", "| String 1: ", "| String 2: ");
                    if (anag) {
                        System.out.println("| Anagram Found!");
                    } else {
                        System.out.println("| ERROR: Anagram Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("| Word Count: " + stringEditor.countWords("| Enter string for word count: "));
                    break;

                case 5:
                    System.out.println("| Character Count: " + stringEditor.countChar());
                    break;

                case 6: 
                    System.out.println("| Substring index: " + stringEditor.findSubstring("| Substring Finder: ", "| Text: ", "| Find: "));
                    break;

                case 7:
                    System.out.println("| Result: " + stringEditor.transformToLowerCase("| Transform to lowercase: "));
                    break;

                case 8:
                    System.out.println("| Result: " + stringEditor.transformToUpperCase("| Transform to UPPERCASE: "));
                    break;

                case 9:
                    System.out.println("| Result: " + stringEditor.removeVowels("| Enter a string for vowel removal: "));
                    break;

                case 10:
                    System.out.println("| Result: " + stringEditor.removeConsonants("| Enter a string for consonant removal: "));
                    break;

                default:
                    System.out.println("| Improper Input!");
                    break;
            }
        }
    }

}
