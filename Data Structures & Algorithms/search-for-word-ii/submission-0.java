class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = buildTrie(words);
        List<String> result = new ArrayList<>();

        int rows = board.length, cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                search(board, r, c, root, result);
            }
        }

        return result;
    }

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String s : words) {
            TrieNode node = root;
            for (char c : s.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }
                node = node.children[index];
            }
            node.word = s;
        }
        return root;
    }

    private void search(char[][] board, int row, int col, TrieNode node, List<String> result) {
        char c = board[row][col];
        if (c == '#') return;

        if (node.children[c - 'a'] == null) return;
        node = node.children[c - 'a'];

        if (node.word != null) {
            result.add(node.word);
            node.word = null;
        }

        board[row][col] = '#';
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        for (int[] dir : directions) {
            int nr = row + dir[0], nc = col + dir[1];
            if (nr >= 0 && nc >= 0 && nr < board.length && nc < board[0].length) {
                search(board, nr, nc, node, result);
            }
        }
        board[row][col] = c;
    }
}
