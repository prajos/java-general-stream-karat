package org.example.test.program.karat;

public class LongestCommonSubsequence {

    /**
     * Calculates the length of the Longest Common Subsequence using dynamic programming.
     * Time Complexity: O(m*n), Space Complexity: O(m*n)
     */
    public int lcsLength(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();
        int[][] dp = new int[m + 1][n + 1];

        // Build the dp table in a bottom-up fashion
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0; // Base case: LCS with an empty string is 0
                } else if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    // If characters match, increment the diagonal value
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // If characters don't match, take the maximum from the cell above or to the left
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n]; // The value in the bottom-right corner is the length of the LCS
    }

    /**
     * Reconstructs one of the actual Longest Common Subsequences.
     */
    public String reconstructLCS(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();
        int[][] dp = new int[m + 1][n + 1];

        // Fill the dp table (same as lcsLength method)
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) dp[i][j] = 0;
                else if (str1.charAt(i - 1) == str2.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1] + 1;
                else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        // Trace back from the bottom-right corner to find the subsequence
        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                lcs.append(str1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--; // Move up
            } else {
                j--; // Move left
            }
        }

        // The sequence is built in reverse order during traceback, so reverse it
        return lcs.reverse().toString();
    }

    public static void main(String[] args){

        LongestCommonSubsequence solver = new LongestCommonSubsequence();
        System.out.println("Hello LCH..! ");

        String S1 = "AGGTAB";
        String S2 = "GXTXAYB";

        // Calculate length
        int length = solver.lcsLength(S1, S2);
        System.out.println("Length of LCS is: " + length); // Output: 4

        // Reconstruct and print the sequence
        String subsequence = solver.reconstructLCS(S1, S2);
        System.out.println("Longest Common Subsequence: " + subsequence); // Output: GTAB

    }


}


/*

The Longest Common Subsequence (LCS) is a sequence of characters that appears in the same order in two or more strings. It is the longest sequence of characters that is present in all the strings, and it is not necessarily contiguous (i.e., the characters can appear in any order within the string). For example, given the strings “abcdef” and “abcfed”, the LCS is “abc” because it appears in both strings and is the longest sequence of characters common to both strings.

LCS is a well-studied problem in computer science and has many applications in fields such as bioinformatics, text editing, and version control. It is often used to compare and align sequences of DNA, protein, or text, and to identify similarities and differences between them.

There are several algorithms for finding the LCS of two or more strings, and they differ in terms of their time and space complexity. Some of the most common algorithms for finding LCS include dynamic programming, divide and conquer, and suffix trees.

In this blog, we will discuss the algorithm for finding LCS and its implementation in Java interview questions. We will also look at some examples of LCS and its applications in various fields. Finally, we will test the Java LCS program and summarize the key points.

Examples and Explanation of LCS: Here are some examples of LCS
1. Given the strings “abcdef” and “abcfed”, the LCS is “abc” because it appears in both strings and is the longest sequence of characters common to both strings.
2. Given the strings “abcdefg” and “abcefgh”, the LCS is “abcef” because it appears in both strings and is the longest sequence of characters common to both strings.
3. Given the strings “abcdef” and “cdefgh”, the LCS is “cdef” because it appears in both strings and is the longest sequence of characters common to both strings.
4. Given the strings “abcdef” and “bcdefg”, the LCS is “bcdef” because it appears in both strings and is the longest sequence of characters common to both strings.
5. Given the strings “abcdef” and “efghij”, the LCS is “” (empty string) because there are no common characters between the two strings.

Applications of LCS: There are several applications of the Longest Common Subsequence (LCS) algorithm in various fields, including:
1. Bioinformatics: LCS is often used to compare and align sequences of DNA, protein, or other biological molecules. It can help identify similarities and differences between the sequences, and it is a key tool in the analysis of genetic data.
2. Text editing: LCS can be used to compare and merge text documents, and to identify changes made to a document over time. This is useful in version control systems, where multiple users may make changes to the same document.
3. Data compression: LCS can be used to compress data by identifying common patterns and replacing them with shorter sequences.
4. Machine learning: LCS can be used in machine learning algorithms to identify patterns in data and to make predictions.
5. Speech recognition: LCS can be used to compare speech patterns and to identify common features in different languages. This can be useful in developing speech recognition systems that can understand multiple languages.
6. Natural language processing: LCS can be used in natural language processing algorithms to identify common patterns in text and to improve the accuracy of language models.
7. Data mining: LCS can be used to identify patterns and trends in large datasets, and to uncover hidden relationships between different variables.

Algorithm for finding LCS:
There are several algorithms for finding the Longest Common Subsequence (LCS) of two or more strings. One of the most common algorithms is dynamic programming, which solves the problem by building up solutions to smaller subproblems.

The basic idea behind the dynamic programming algorithm for LCS is as follows:
1. Initialize a two-dimensional array, where the rows correspond to the characters in the first string and the columns correspond to the characters in the second string.
2. For each character in the first string, compare it to each character in the second string. If the characters are the same, increment the value in the array at that position by 1. If the characters are different, take the maximum value between the value in the array at the current position and the value in the array at the position above and to the left.
3. Repeat step 2 until all characters in both strings have been compared.
The LCS is the maximum value in the array.

Here is the pseudocode for the dynamic programming algorithm for LCS:

* */
