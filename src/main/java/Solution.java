import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        UnionFind uf = new UnionFind(n);

        for (List<Integer> p : pairs) {
            uf.unify(p.get(0), p.get(1));
        }

        Map<Integer, PriorityQueue<Character>> chars = new HashMap<>();
        Map<Integer, List<Integer>> indices = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = uf.find(i);

            chars.computeIfAbsent(root, k -> new PriorityQueue<>())
                 .offer(s.charAt(i));

            indices.computeIfAbsent(root, k -> new ArrayList<>())
                   .add(i);
        }

        char[] arr = new char[n];

        for (int root : chars.keySet()) {
            PriorityQueue<Character> pq = chars.get(root);
            List<Integer> list = indices.get(root);

            for (int idx : list) {
                arr[idx] = pq.poll();
            }
        }

        return new String(arr);
    }
}

class UnionFind {
    int edges;
    int[] parent;
    int[] sizes;
    int numberOfElements;

    public UnionFind(int edges) {
        this.edges = edges;
        parent = new int[edges];

        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        sizes = new int[edges];
        Arrays.fill(sizes, 1);
        numberOfElements = edges;
    }

    public int getNumberOfElements() {
        return numberOfElements;
    }

    public boolean isConnected(int node1, int node2) {
        return find(node1) == find(node2);
    }

    public int find(int p) {
        int root = p;

        while (root != parent[root]) {
            root = parent[root];
        }

        while (p != root) {
            int next = parent[p];
            parent[p] = root;
            p = next;
        }

        return root;
    }

    public boolean unify(int node1, int node2) {
        if (isConnected(node1, node2)) {
            return false;
        }

        int parent1 = find(node1);
        int parent2 = find(node2);

        if (sizes[parent1] < sizes[parent2]) {
            sizes[parent2] += sizes[parent1];
            parent[parent1] = parent2;
            sizes[parent1] = 0;
        } else {
            sizes[parent1] += sizes[parent2];
            parent[parent2] = parent1;
            sizes[parent2] = 0;
        }

        numberOfElements--;
        return true;
    }
}