class TrieNode {
    HashMap<Character, TrieNode> children = new HashMap<>();
    boolean endOfWord = false;
}

class WordDictionary {
    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;
        for (char c : word.toCharArray()) {
            curr.children.putIfAbsent(c, new TrieNode());
            curr = curr.children.get(c);
        }

        curr.endOfWord = true;
    }

    public boolean search(String word) {
        return searchInRange(word, 0, root);
    }

    private boolean searchInRange(String word, int start, TrieNode root) {
        TrieNode curr = root;
        for (int i = start; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c == '.') {
                for (TrieNode child : curr.children.values()) {
                    if (child != null && searchInRange(word, i + 1, child)) {
                        return true;
                    }
                }
                return false;
            } else {
                if (!curr.children.containsKey(c)) {
                    return false;
                } else {
                    curr = curr.children.get(c);
                }
            }
        }

        return curr.endOfWord;
    }
}
