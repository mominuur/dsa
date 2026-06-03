package practice.graph.algorithms;

/**
 * This class demonstrates various implementations of the Disjoint Set Union (DSU) or Union-Find data structure.
 * DSU is used to manage a partition of a set into disjoint subsets. It provides two main operations:
 * 1. find: Determine which subset an element belongs to (returns the representative of the subset).
 * 2. union: Join two subsets into a single subset.
 *
 * We explore three main types:
 * 1. Basic DSU: A simple implementation without optimizations.
 * 2. DSU with Union by Rank and Path Compression: A highly optimized version.
 * 3. DSU with Union by Size and Path Compression: An alternative and equally effective optimized version.
 */
public class _9_DisjointSetUnion {

    /**
     * -----------------------------------------------------------------
     * Implementation 1: DSU with Union by Rank and Path Compression
     * -----------------------------------------------------------------
     * This is the most common and classic optimized implementation.
     * - Path Compression: Flattens the tree during `find` operations.
     * - Union by Rank: Merges shorter trees into taller ones to keep the tree height low.
     */
    static class DSU_UnionByRank {
        private final int[] parent;
        private final int[] rank; // Stores the "rank" or upper-bound height of the tree

        public DSU_UnionByRank(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i; // Initially, each element is its own parent
                rank[i] = 0;   // Initially, rank of each tree is 0
            }
        }

        /**
         * Finds the representative of the set containing 'i' with path compression.
         */
        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            // Path Compression: Set the parent of 'i' directly to the root.
            return parent[i] = find(parent[i]);
        }

        /**
         * Merges the sets containing 'x' and 'y' using union by rank.
         */
        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX != rootY) {
                // Attach the smaller rank tree under the root of the higher rank tree
                if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else {
                    // If ranks are the same, make one the root and increment its rank
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }

    /**
     * -----------------------------------------------------------------
     * Implementation 2: DSU with Union by Size and Path Compression
     * -----------------------------------------------------------------
     * A popular and effective alternative to Union by Rank.
     * - Path Compression: Flattens the tree during `find` operations.
     * - Union by Size: Merges smaller trees into larger ones to keep the tree balanced.
     */
    static class DSU_UnionBySize {
        private final int[] parent;
        private final int[] size; // Stores the number of elements in the tree

        public DSU_UnionBySize(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1; // Each set initially has a size of 1
            }
        }

        /**
         * Finds the representative of the set containing 'i' with path compression.
         */
        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            // Path Compression
            return parent[i] = find(parent[i]);
        }

        /**
         * Merges the sets containing 'x' and 'y' using union by size.
         */
        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX != rootY) {
                // Attach the smaller size tree under the root of the larger size tree
                if (size[rootX] < size[rootY]) {
                    parent[rootX] = rootY;
                    size[rootY] += size[rootX];
                } else { // size[rootX] >= size[rootY]
                    parent[rootY] = rootX;
                    size[rootX] += size[rootY];
                }
            }
        }
    }

    /**
     * -----------------------------------------------------------------
     * Implementation 3: Basic DSU (without optimizations)
     * -----------------------------------------------------------------
     * This is a naive implementation to demonstrate the core concept.
     * - `find` traverses up to the root without path compression.
     * - `union` merges two trees without considering rank or size.
     * This can lead to O(n) complexity for operations in the worst case (a skewed tree).
     */
    static class BasicDSU {
        private final int[] parent;

        public BasicDSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i; // Each element is its own parent initially
            }
        }

        /**
         * Finds the representative of the set containing 'i' without path compression.
         */
        public int find(int i) {
            // Traverse up the tree until we find the root
            while (parent[i] != i) {
                i = parent[i];
            }
            return i;
        }

        /**
         * Merges the sets containing 'x' and 'y' naively.
         */
        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX != rootY) {
                // Arbitrarily make one root the parent of the other
                parent[rootX] = rootY;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Testing DSU with Union by Rank ---");
        int n = 7;
        DSU_UnionByRank dsuRank = new DSU_UnionByRank(n);
        dsuRank.union(0, 1);
        dsuRank.union(1, 2);
        dsuRank.union(3, 4);
        dsuRank.union(5, 6);
        dsuRank.union(4, 5);
        dsuRank.union(2, 6);

        // All elements should now be in the same set.
        // Let's check if 0 and 6 are in the same set.
        System.out.println("Are 0 and 6 in the same set? " + (dsuRank.find(0) == dsuRank.find(6))); // Expected: true
        // Let's check if 3 and 1 are in the same set.
        System.out.println("Are 3 and 1 in the same set? " + (dsuRank.find(3) == dsuRank.find(1))); // Expected: true
        System.out.println("Representative for 0: " + dsuRank.find(0));
        System.out.println("Representative for 6: " + dsuRank.find(6));

        System.out.println("\n--- Testing DSU with Union by Size ---");
        DSU_UnionBySize dsuSize = new DSU_UnionBySize(n);
        dsuSize.union(0, 1);
        dsuSize.union(1, 2);
        dsuSize.union(3, 4);
        dsuSize.union(5, 6);
        dsuSize.union(4, 5);
        dsuSize.union(2, 6);

        // All elements should now be in the same set.
        // Let's check if 0 and 6 are in the same set.
        System.out.println("Are 0 and 6 in the same set? " + (dsuSize.find(0) == dsuSize.find(6))); // Expected: true
        // Let's check if 3 and 1 are in the same set.
        System.out.println("Are 3 and 1 in the same set? " + (dsuSize.find(3) == dsuSize.find(1))); // Expected: true
        System.out.println("Representative for 0: " + dsuSize.find(0));
        System.out.println("Representative for 6: " + dsuSize.find(6));

        System.out.println("\n--- Testing Basic DSU (no optimizations) ---");
        BasicDSU basicDsu = new BasicDSU(n);
        basicDsu.union(0, 1);
        basicDsu.union(1, 2);
        basicDsu.union(3, 4);
        basicDsu.union(5, 6);
        basicDsu.union(4, 5);
        basicDsu.union(2, 6);

        // All elements should now be in the same set.
        // Let's check if 0 and 6 are in the same set.
        System.out.println("Are 0 and 6 in the same set? " + (basicDsu.find(0) == basicDsu.find(6))); // Expected: true
        // Let's check if 3 and 1 are in the same set.
        System.out.println("Are 3 and 1 in the same set? " + (basicDsu.find(3) == basicDsu.find(1))); // Expected: true
        System.out.println("Representative for 0: " + basicDsu.find(0));
        System.out.println("Representative for 6: " + basicDsu.find(6));
    }
}