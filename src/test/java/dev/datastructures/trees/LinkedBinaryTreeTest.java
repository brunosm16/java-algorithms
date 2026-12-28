package dev.datastructures.trees;

import dev.list.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LinkedBinaryTreeTest {
    @Test
    void validateRejectsNullPosition() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, () -> tree.validate(null));

        assertEquals("Invalid position type.", exception.getMessage());
    }

    @Test
    void validateRejectsPositionThatIsNotATreeNode() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> position = () -> "outside";

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, () -> tree.validate(position));

        assertEquals("Invalid position type.", exception.getMessage());
    }

    @Test
    void validateRejectsDefunctNode() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> node = new LinkedBinaryTree.Node<>("removed", null, null, null);
        node.setParent(node);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, () -> tree.validate(node));

        assertEquals("Position is not longer available in the tree", exception.getMessage());
    }

    @Test
    void validateReturnsSameNodeWhenParentIsNull() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> node = new LinkedBinaryTree.Node<>("root", null, null, null);

        assertSame(node, tree.validate(node));
    }

    @Test
    void validateReturnsSameNodeWhenParentIsAnotherNode() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> parent = new LinkedBinaryTree.Node<>("parent", null, null, null);
        LinkedBinaryTree.Node<String> node = new LinkedBinaryTree.Node<>("child", null, null, null);
        node.setParent(parent);
        parent.setLeft(node);

        assertSame(node, tree.validate(node));
    }

    @Test
    void validateAcceptsNodeWithNullElement() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> node = new LinkedBinaryTree.Node<>(null, null, null, null);

        assertSame(node, tree.validate(node));
    }

    @Test
    void parentReturnsNullForRoot() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> root = new LinkedBinaryTree.Node<>("root", null, null, null);
        tree.root = root;

        assertNull(tree.parent(root));
    }

    @Test
    void parentReturnsSameParentForLeftChild() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> parent = new LinkedBinaryTree.Node<>("parent", null, null, null);
        LinkedBinaryTree.Node<String> child = new LinkedBinaryTree.Node<>("left", null, null, null);
        child.setParent(parent);
        parent.setLeft(child);
        tree.root = parent;

        assertSame(parent, tree.parent(child));
    }

    @Test
    void parentReturnsImmediateParentForRightGrandchild() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> root = new LinkedBinaryTree.Node<>("root", null, null, null);
        LinkedBinaryTree.Node<String> parent = new LinkedBinaryTree.Node<>("parent", null, null, null);
        LinkedBinaryTree.Node<String> child = new LinkedBinaryTree.Node<>("right", null, null, null);
        parent.setParent(root);
        root.setRight(parent);
        child.setParent(parent);
        parent.setRight(child);
        tree.root = root;

        assertSame(parent, tree.parent(child));
    }

    @Test
    void leftReturnsNullForLeaf() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> leaf = new LinkedBinaryTree.Node<>("leaf", null, null, null);

        assertNull(tree.left(leaf));
    }

    @Test
    void leftReturnsNullWhenOnlyRightChildExists() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> right = new LinkedBinaryTree.Node<>("right", null, null, null);
        LinkedBinaryTree.Node<String> node = new LinkedBinaryTree.Node<>("parent", null, null, right);
        right.setParent(node);

        assertNull(tree.left(node));
    }

    @Test
    void leftReturnsSameLeftChildWhenBothChildrenExist() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> left = new LinkedBinaryTree.Node<>("left", null, null, null);
        LinkedBinaryTree.Node<String> right = new LinkedBinaryTree.Node<>("right", null, null, null);
        LinkedBinaryTree.Node<String> node = new LinkedBinaryTree.Node<>("parent", null, left, right);
        left.setParent(node);
        right.setParent(node);

        assertSame(left, tree.left(node));
    }

    @Test
    void rightReturnsNullForLeaf() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> leaf = new LinkedBinaryTree.Node<>("leaf", null, null, null);

        assertNull(tree.right(leaf));
    }

    @Test
    void rightReturnsNullWhenOnlyLeftChildExists() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> left = new LinkedBinaryTree.Node<>("left", null, null, null);
        LinkedBinaryTree.Node<String> node = new LinkedBinaryTree.Node<>("parent", null, left, null);
        left.setParent(node);

        assertNull(tree.right(node));
    }

    @Test
    void rightReturnsSameRightChildWhenBothChildrenExist() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        LinkedBinaryTree.Node<String> left = new LinkedBinaryTree.Node<>("left", null, null, null);
        LinkedBinaryTree.Node<String> right = new LinkedBinaryTree.Node<>("right", null, null, null);
        LinkedBinaryTree.Node<String> node = new LinkedBinaryTree.Node<>("parent", null, left, right);
        left.setParent(node);
        right.setParent(node);

        assertSame(right, tree.right(node));
    }
}
