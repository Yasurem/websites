package Practice;

/* Create a Java program that serves as a toolkit for string manipulation. 
    The toolkit should include a set of functions that perform various operations on strings. 
    Each method should focus on a specific aspect of string manipulation, 
    utilizing relevant Java string methods.
*/

public class StringToolKit {

// 1. String Reversal
    String stringReversal(String firstString) {
        // Check string validity
        if (firstString.trim().isEmpty()) {
            return "String is empty!";
        }

        // Reverse string
        // Create string container
        String reversedString = "";

        for (int i = firstString.trim().length() - 1; i >= 0; i--) {
            reversedString = reversedString + firstString.charAt(i);
        }

        return reversedString;
    }

// 2. Palindrome Checker
    boolean isPalindrome(String firstString) {
        if (firstString.trim().isEmpty()) {
            System.out.println("String is empty!");
            return false;
        }

        int strLength = firstString.length();
        for(int i = 0; i < strLength/2; i++) {
            if (firstString.charAt(i) != firstString.charAt(strLength - 1 - i)) {
                return false;
            }
        }

        return true;
    }

// 3. Anagram Checker
    boolean areAnagram(String firstString, String secondString) {
        firstString = firstString.trim();
        secondString = secondString.trim();

        // Check validity
        if(firstString.isEmpty() || secondString.isEmpty() || firstString.length() != secondString.length()) {
            System.out.println("Not an anagram!");
            return false;
        }

        char[] tmp = secondString.toCharArray();

        for (int i = 0; i < firstString.length(); i++) {
            int flag = 0;

            for(int j = 0; j < secondString.length(); j++) {
                if(firstString.charAt(i) == tmp[j]) {
                    tmp[j] = '-';
                    flag = 1;
                    break;
                }
            }

            if (flag == 0) {
                return false;
            }
        }

        return true;
    }

// 4. Word Count: Implement a function that counts the number of words in a given string. 
    int countWords(String firstString) {
        if (firstString.trim().isEmpty()) {
            return 0;
        }

        String[] words = firstString.split("\\s+");

        return words.length;
    }

// 5. Character Count: Implement a method that counts the total number of characters in the firstString (excluding spaces).
    int countChar(String firstString) {
        if(firstString.trim().isEmpty()) {
            return 0;
        }

        int charCount = 0;
        for (int i = 0; i < firstString.length(); i++) {
            if(firstString.charAt(i) != ' ') {
                charCount++;
            }
        }

        return charCount;
    }

// 6. Substring Finder: Implement a method that finds all occurrences of a specified substring in a given string.
    String findSubstring(String firstString, String secondString) {
        // Check validity 
        if(firstString.trim().isEmpty() || secondString.trim().isEmpty()) {
            return "Improper inputs!";
        }

        // Find if secondString exists within the first String
        if(!firstString.contains(secondString)) {
            return "String not found!";
        }


        // Get the index where second string exists
        int index = firstString.indexOf(secondString);
        boolean isFound = false;

        String locations = "";
        while(index != -1) {
            isFound = true;
            locations += index + " ";
            index = firstString.indexOf(secondString, index + 1);
        }

        if(!isFound) {
            return "String not found.";
        }

        return locations.trim();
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
        return firstString.replaceAll("(?i)[aeiou]", "");
    }

// 10.  Consonant Remover: Implement a function that removes all consonant from a given string.
    String removeConsonants(String firstString) {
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
