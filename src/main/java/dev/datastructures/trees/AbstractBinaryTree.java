package dev.datastructures.trees;

import dev.list.Position;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class AbstractBinaryTree<E> extends AbstractTree<E> implements BinaryTree<E> {
    @Override
    public Position<E> sibling(Position<E> p) throws IllegalArgumentException {
        Position<E> parent = parent(p);

        // Root has no sibling
        if (parent == null) {
            return null;
        }

        if (p == left(parent)) {
            return right(parent(p));
        }

        return left(parent(p));
    }

    @Override
    public int numChildren(Position<E> p) throws IllegalArgumentException {
        int count = 0;

        if (left(p) != null) {
            count++;
        }

        if (right(p) != null) {
            count++;
        }

        return count;
    }

    @Override
    public Iterable<Position<E>> children(Position<E> p) throws IllegalArgumentException {
        List<Position<E>> snapshotChildren = new ArrayList<>(2);

        if (left(p) != null) {
            snapshotChildren.add(left(p));
        }

        if (right(p) != null) {
            snapshotChildren.add(right(p));
        }

        return snapshotChildren;
    }
}
