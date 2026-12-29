package dev.datastructures.trees;

import dev.list.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

    @Test
    void addRootToEmptyTreeReturnsRootAndSetsSizeToOne() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();

        Position<String> root = tree.addRoot("root");

        assertSame(root, tree.root());
        assertEquals("root", root.getElement());
        assertEquals(1, tree.size());
        assertFalse(tree.isEmpty());
        assertNull(tree.parent(root));
        assertNull(tree.left(root));
        assertNull(tree.right(root));
    }

    @Test
    void addRootAcceptsNullElement() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();

        Position<String> root = tree.addRoot(null);

        assertSame(root, tree.root());
        assertNull(root.getElement());
        assertEquals(1, tree.size());
        assertFalse(tree.isEmpty());
        assertNull(tree.parent(root));
        assertNull(tree.left(root));
        assertNull(tree.right(root));
    }

    @Test
    void addRootRejectsNonEmptyTreeWithoutChangingRootOrSize() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> original = tree.addRoot("original");

        IllegalStateException exception = assertThrows(
                IllegalStateException.class, () -> tree.addRoot("replacement"));

        assertEquals("Tree is not empty, root cannot be added.", exception.getMessage());
        assertSame(original, tree.root());
        assertEquals("original", original.getElement());
        assertEquals(1, tree.size());
        assertFalse(tree.isEmpty());
        assertNull(tree.parent(original));
        assertNull(tree.left(original));
        assertNull(tree.right(original));
    }

    @Test
    void addLeftReturnsNewChildAndIncrementsSize() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        int originalSize = tree.size();

        Position<String> child = tree.addLeft(root, "left");

        assertSame(child, tree.left(root));
        assertSame(root, tree.parent(child));
        assertSame(root, tree.root());
        assertEquals("left", child.getElement());
        assertEquals(originalSize + 1, tree.size());
        assertNull(tree.left(child));
        assertNull(tree.right(child));
        assertNull(tree.right(root));
    }

    @Test
    void addLeftAcceptsNullElement() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        int originalSize = tree.size();

        Position<String> child = tree.addLeft(root, null);

        assertSame(child, tree.left(root));
        assertSame(root, tree.parent(child));
        assertNull(child.getElement());
        assertEquals(originalSize + 1, tree.size());
        assertNull(tree.left(child));
        assertNull(tree.right(child));
    }

    @Test
    void addLeftToNonRootNodePreservesExistingRightChild() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        LinkedBinaryTree.Node<String> parent = tree.validate(tree.addLeft(root, "parent"));
        LinkedBinaryTree.Node<String> right = new LinkedBinaryTree.Node<>("right", parent, null, null);
        parent.setRight(right);
        int originalSize = tree.size();

        Position<String> child = tree.addLeft(parent, "left");

        assertSame(child, tree.left(parent));
        assertSame(parent, tree.parent(child));
        assertSame(right, tree.right(parent));
        assertSame(parent, tree.parent(right));
        assertSame(parent, tree.left(root));
        assertSame(root, tree.root());
        assertEquals("left", child.getElement());
        assertEquals(originalSize + 1, tree.size());
    }

    @Test
    void addLeftRejectsExistingLeftChildWithoutChangingTree() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> original = tree.addLeft(root, null);
        int originalSize = tree.size();

        IllegalStateException exception = assertThrows(
                IllegalStateException.class, () -> tree.addLeft(root, "replacement"));

        assertEquals("Position p already has a left child", exception.getMessage());
        assertSame(original, tree.left(root));
        assertSame(root, tree.parent(original));
        assertSame(root, tree.root());
        assertNull(original.getElement());
        assertEquals(originalSize, tree.size());
        assertNull(tree.left(original));
        assertNull(tree.right(original));
        assertNull(tree.right(root));
    }
}
