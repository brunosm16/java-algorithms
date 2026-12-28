package dev.datastructures.trees;

import dev.list.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}
