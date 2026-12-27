class TrieNode {
    HashMap<Character, TrieNode> children;
    int noOfWords;

    TrieNode() {
        children = new HashMap<>();
        noOfWords = 0;
    }
}

class Solution {
    TrieNode root = new TrieNode();

    private void insert(String word) {
        TrieNode curr = root;
        for (Character c : word.toCharArray()) {
            curr.children.putIfAbsent(c, new TrieNode());
            curr = curr.children.get(c);
            curr.noOfWords++;
        }
    }

    private int score(String word) {
        TrieNode curr = root;
        int total = 0;
        for (char c : word.toCharArray()) {
            curr = curr.children.get(c);
            total += curr.noOfWords;
        }
        return total;
    }

    public int[] sumPrefixScores(String[] words) {
        for (String word : words) {
            insert(word);
        }

        int[] result = new int[words.length];

        for (int i = 0; i < words.length; i++) {
            int totalForWord = score(words[i]);
            result[i] = totalForWord;
        }

        return result;
    }
}

/**

Constraints:
1. words array will never be empty
2. Each word length will always be greater than 0
3. A full string is counted as a prefix of itself
4. Result will be an array where each element is the sumPrefixScore of the word at that index
5. Each word will always have english lowercase letters

Approach:
1. Build a Trie ---- Prefix Tree and insert all the words
2. Loop through words; for each word, have a sliding window
3. Get the no of words which have prefix for each window length
4. Add no of words found for each window length
5. Store in the same index in result array and move to the new word string

Time and Space complexity:
For creating the Trie
1. Time - O(N * L) where N is len(words) and L is len(longest word where nodes need to be added)
2. Space - O(N * total no of characters in all words)

For getting sumPrefixScore:
1. Time - O(N^2 * total no of characters in all words)


Scratch Pad:

                        root
                a               b - end
                b - end         c - end
                c - end
                       

 */