class Solution {

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode node = root;
            node.refCount++;
            for (char c : word.toCharArray()) {
                node = node.children.computeIfAbsent(c, k -> new TrieNode());
                node.refCount = node.refCount + 1;
            }
            node.isEndOfWord = true;
        }

        Set<String> result = new HashSet<>();

        int n = board.length;
        int m = board[0].length;

        StringBuilder builder = new StringBuilder();
        Set<Integer> path = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                search(i, j, n, m, board, root, builder, path, result);
            }
        }

        return new ArrayList<>(result);
    }

    private int search(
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
            || node.refCount == 0
        ) {
            return 0;
        }

        current.append(board[i][j]);
        path.add(index);

        TrieNode next = node.children.get(board[i][j]);
        if (next.isEndOfWord) {
            result.add(current.toString());
        }

        int count = 0;
        count += search(i, j + 1, n, m, board, next, current, path, result);
        count += search(i, j - 1, n, m, board, next, current, path, result);
        count += search(i + 1, j, n, m, board, next, current, path, result);
        count += search(i - 1, j, n, m, board, next, current, path, result);

        current.setLength(current.length() - 1);
        path.remove(index);

        next.refCount = next.refCount - count;

        return count;
    }

    private class TrieNode {
        final Map<Character, TrieNode> children = new HashMap<>();
        boolean isEndOfWord;
        int refCount;
    }
}
