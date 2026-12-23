package dev.datastructures.trees;

import dev.list.Position;

public abstract class AbstractTree<E> implements Tree<E> {
    @Override
    public boolean isInternal(Position<E> p) throws IllegalArgumentException {
        return numChildren(p) > 0;
    }

    @Override
    public boolean isExternal(Position<E> p) throws IllegalArgumentException {
        return numChildren(p) == 0;
    }

    @Override
    public boolean isRoot(Position<E> p) throws IllegalArgumentException {
        return p == root();
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    /**
     * Running time: O(dp + 1), where dp is the depth of p in the tree, the algorithm uses
     * a constant-time recursive step for each ancestor of p, thus in the worst-case the
     * algorithm runs in O(n).
     */
    public int depth(Position<E> p) {
        if (isRoot(p)) {
            return 0;
        }

        return 1 + depth(parent(p));
    }

    /**
     * Takes the maximum of depths in a tree, this is ot a good approach,
     * since at the worst-case the execution is quadratic.
     */
    private int heightBad() {
        int height = 0;
        for (Position<E> p : positions()) {
            if (isExternal(p)) {
                height = Math.max(height, depth(p));
            }
        }

        return height;
    }

    private int height(Position<E> p) {
        // Base case is 0 when node is external.
        int height = 0;

        for(Position<E> pos : positions()) {
            height = Math.max(height, 1 + height(pos));
        }

        return height;
    }
}
