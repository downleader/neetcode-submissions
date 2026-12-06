class Solution {

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                TrieNode child = node.children.get(c);
                if (child == null) {
                    child = new TrieNode();
                    node.children.put(c, child);
                }
                node = child;
            }
            node.isEndOfWord = true;
        }

        Set<String> result = new HashSet<>();

        int n = board.length;
        int m = board[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                StringBuilder builder = new StringBuilder();
                Set<Integer> path = new HashSet<>();
                search(i, j, n, m, board, root, builder, path, result);
            }
        }

        return new ArrayList<>(result);
    }

    private void search(
        int i,
        int j,
        int n,
        int m,
        char[][] board,
        TrieNode node,
        StringBuilder current,
        Set<Integer> path,
        Set<String> result
    ) {
        int index = i * m + j;
        if (i < 0 || i >= n || j < 0 || j >= m
            || path.contains(index)
            || !node.children.containsKey(board[i][j])
        ) {
            return;
        }

        current.append(board[i][j]);
        path.add(index);

        TrieNode next = node.children.get(board[i][j]);
        if (next.isEndOfWord) {
            result.add(current.toString());
        }

        search(i, j + 1, n, m, board, next, current, path, result);
        search(i, j - 1, n, m, board, next, current, path, result);
        search(i + 1, j, n, m, board, next, current, path, result);
        search(i - 1, j, n, m, board, next, current, path, result);

        current.setLength(current.length() - 1);
        path.remove(index);
    }

    private class TrieNode {
        final Map<Character, TrieNode> children = new HashMap<>();
        boolean isEndOfWord;
    }
}
