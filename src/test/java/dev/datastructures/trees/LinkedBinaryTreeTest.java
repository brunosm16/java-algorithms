package dev.datastructures.trees;

import dev.list.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        Position<String> root = tree.addRoot("root");
        Position<String> parent = tree.addRight(root, "parent");
        Position<String> child = tree.addRight(parent, "right");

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
        Position<String> node = tree.addRoot("parent");
        tree.addRight(node, "right");

        assertNull(tree.left(node));
    }

    @Test
    void leftReturnsSameLeftChildWhenBothChildrenExist() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> node = tree.addRoot("parent");
        Position<String> left = tree.addLeft(node, "left");
        tree.addRight(node, "right");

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
        Position<String> node = tree.addRoot("parent");
        tree.addLeft(node, "left");
        Position<String> right = tree.addRight(node, "right");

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
        Position<String> parent = tree.addLeft(root, "parent");
        Position<String> right = tree.addRight(parent, "right");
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

    @Test
    void addRightReturnsNewChildAndIncrementsSize() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        int originalSize = tree.size();

        Position<String> child = tree.addRight(root, "right");

        assertSame(child, tree.right(root));
        assertSame(root, tree.parent(child));
        assertSame(root, tree.root());
        assertEquals("right", child.getElement());
        assertEquals(originalSize + 1, tree.size());
        assertNull(tree.left(child));
        assertNull(tree.right(child));
        assertNull(tree.left(root));
    }

    @Test
    void addRightAcceptsNullElement() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        int originalSize = tree.size();

        Position<String> child = tree.addRight(root, null);

        assertSame(child, tree.right(root));
        assertSame(root, tree.parent(child));
        assertNull(child.getElement());
        assertEquals(originalSize + 1, tree.size());
        assertNull(tree.left(child));
        assertNull(tree.right(child));
    }

    @Test
    void addRightToNonRootNodePreservesExistingLeftChild() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> parent = tree.addRight(root, "parent");
        Position<String> left = tree.addLeft(parent, "left");
        int originalSize = tree.size();

        Position<String> child = tree.addRight(parent, "right");

        assertSame(child, tree.right(parent));
        assertSame(parent, tree.parent(child));
        assertSame(left, tree.left(parent));
        assertSame(parent, tree.parent(left));
        assertSame(parent, tree.right(root));
        assertSame(root, tree.root());
        assertEquals("right", child.getElement());
        assertEquals(originalSize + 1, tree.size());
    }

    @Test
    void addRightRejectsExistingRightChildWithoutChangingTree() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> original = tree.addRight(root, null);
        int originalSize = tree.size();

        IllegalStateException exception = assertThrows(
                IllegalStateException.class, () -> tree.addRight(root, "replacement"));

        assertEquals("Position p already has a right child", exception.getMessage());
        assertSame(original, tree.right(root));
        assertSame(root, tree.parent(original));
        assertSame(root, tree.root());
        assertNull(original.getElement());
        assertEquals(originalSize, tree.size());
        assertNull(tree.left(original));
        assertNull(tree.right(original));
        assertNull(tree.left(root));
    }
    @Test
    void attachTransfersBothSubtreesAndEmptiesDonors() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        LinkedBinaryTree<String> leftTree = new LinkedBinaryTree<>();
        Position<String> leftRoot = leftTree.addRoot("left");
        Position<String> leftChild = leftTree.addLeft(leftRoot, "left child");
        LinkedBinaryTree<String> rightTree = new LinkedBinaryTree<>();
        Position<String> rightRoot = rightTree.addRoot("right");
        Position<String> rightChild = rightTree.addRight(rightRoot, "right child");

        tree.attach(leftTree, rightTree, root);

        assertSame(root, tree.root());
        assertNull(tree.parent(root));
        assertSame(leftRoot, tree.left(root));
        assertSame(rightRoot, tree.right(root));
        assertSame(root, tree.parent(leftRoot));
        assertSame(root, tree.parent(rightRoot));
        assertSame(leftChild, tree.left(leftRoot));
        assertSame(leftRoot, tree.parent(leftChild));
        assertSame(rightChild, tree.right(rightRoot));
        assertSame(rightRoot, tree.parent(rightChild));
        assertEquals(5, tree.size());
        assertTrue(leftTree.isEmpty());
        assertNull(leftTree.root());
        assertEquals(0, leftTree.size());
        assertTrue(rightTree.isEmpty());
        assertNull(rightTree.root());
        assertEquals(0, rightTree.size());
    }

    @Test
    void attachWithEmptyLeftDonorTransfersOnlyRightSubtree() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        LinkedBinaryTree<String> leftTree = new LinkedBinaryTree<>();
        LinkedBinaryTree<String> rightTree = new LinkedBinaryTree<>();
        Position<String> rightRoot = rightTree.addRoot("right");

        tree.attach(leftTree, rightTree, root);

        assertSame(root, tree.root());
        assertNull(tree.parent(root));
        assertNull(tree.left(root));
        assertSame(rightRoot, tree.right(root));
        assertSame(root, tree.parent(rightRoot));
        assertEquals(2, tree.size());
        assertTrue(leftTree.isEmpty());
        assertNull(leftTree.root());
        assertEquals(0, leftTree.size());
        assertTrue(rightTree.isEmpty());
        assertNull(rightTree.root());
        assertEquals(0, rightTree.size());
    }

    @Test
    void attachWithEmptyRightDonorTransfersOnlyLeftSubtree() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        LinkedBinaryTree<String> leftTree = new LinkedBinaryTree<>();
        Position<String> leftRoot = leftTree.addRoot("left");
        LinkedBinaryTree<String> rightTree = new LinkedBinaryTree<>();

        tree.attach(leftTree, rightTree, root);

        assertSame(root, tree.root());
        assertNull(tree.parent(root));
        assertSame(leftRoot, tree.left(root));
        assertNull(tree.right(root));
        assertSame(root, tree.parent(leftRoot));
        assertEquals(2, tree.size());
        assertTrue(leftTree.isEmpty());
        assertNull(leftTree.root());
        assertEquals(0, leftTree.size());
        assertTrue(rightTree.isEmpty());
        assertNull(rightTree.root());
        assertEquals(0, rightTree.size());
    }

    @Test
    void attachWithBothDonorsEmptyLeavesTreeUnchanged() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        LinkedBinaryTree<String> leftTree = new LinkedBinaryTree<>();
        LinkedBinaryTree<String> rightTree = new LinkedBinaryTree<>();

        tree.attach(leftTree, rightTree, root);

        assertSame(root, tree.root());
        assertNull(tree.parent(root));
        assertNull(tree.left(root));
        assertNull(tree.right(root));
        assertEquals(1, tree.size());
        assertTrue(leftTree.isEmpty());
        assertNull(leftTree.root());
        assertEquals(0, leftTree.size());
        assertTrue(rightTree.isEmpty());
        assertNull(rightTree.root());
        assertEquals(0, rightTree.size());
    }

    @Test
    void attachToNonRootLeafPreservesExistingStructure() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> leaf = tree.addLeft(root, "leaf");
        Position<String> sibling = tree.addRight(root, "sibling");
        LinkedBinaryTree<String> leftTree = new LinkedBinaryTree<>();
        Position<String> leftRoot = leftTree.addRoot("left");
        LinkedBinaryTree<String> rightTree = new LinkedBinaryTree<>();
        Position<String> rightRoot = rightTree.addRoot("right");

        tree.attach(leftTree, rightTree, leaf);

        assertSame(root, tree.root());
        assertSame(leaf, tree.left(root));
        assertSame(root, tree.parent(leaf));
        assertSame(sibling, tree.right(root));
        assertSame(root, tree.parent(sibling));
        assertNull(tree.left(sibling));
        assertNull(tree.right(sibling));
        assertSame(leftRoot, tree.left(leaf));
        assertSame(rightRoot, tree.right(leaf));
        assertSame(leaf, tree.parent(leftRoot));
        assertSame(leaf, tree.parent(rightRoot));
        assertEquals(5, tree.size());
        assertTrue(leftTree.isEmpty());
        assertTrue(rightTree.isEmpty());
    }

    @Test
    void attachRejectsNodeWithLeftChildWithoutChangingTrees() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> left = tree.addLeft(root, "existing left");

        assertAttachRejectsInternalNode(tree);

        assertSame(left, tree.left(root));
        assertSame(root, tree.parent(left));
        assertNull(tree.right(root));
    }

    @Test
    void attachRejectsNodeWithRightChildWithoutChangingTrees() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> right = tree.addRight(root, "existing right");

        assertAttachRejectsInternalNode(tree);

        assertNull(tree.left(root));
        assertSame(right, tree.right(root));
        assertSame(root, tree.parent(right));
    }

    @Test
    void attachRejectsNodeWithBothChildrenWithoutChangingTrees() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> left = tree.addLeft(root, "existing left");
        Position<String> right = tree.addRight(root, "existing right");

        assertAttachRejectsInternalNode(tree);

        assertSame(left, tree.left(root));
        assertSame(root, tree.parent(left));
        assertSame(right, tree.right(root));
        assertSame(root, tree.parent(right));
    }

    private void assertAttachRejectsInternalNode(LinkedBinaryTree<String> tree) {
        Position<String> root = tree.root();
        int originalSize = tree.size();
        LinkedBinaryTree<String> leftTree = new LinkedBinaryTree<>();
        Position<String> leftRoot = leftTree.addRoot("left");
        LinkedBinaryTree<String> rightTree = new LinkedBinaryTree<>();
        Position<String> rightRoot = rightTree.addRoot("right");

        IllegalStateException exception = assertThrows(
                IllegalStateException.class, () -> tree.attach(leftTree, rightTree, root));

        assertEquals("Node to attach must be a leaf.", exception.getMessage());
        assertSame(root, tree.root());
        assertEquals(originalSize, tree.size());
        assertSame(leftRoot, leftTree.root());
        assertNull(leftTree.parent(leftRoot));
        assertEquals(1, leftTree.size());
        assertSame(rightRoot, rightTree.root());
        assertNull(rightTree.parent(rightRoot));
        assertEquals(1, rightTree.size());
    }

    @Test
    void attachRejectsNullPositionWithoutChangingTrees() {
        assertAttachRejectsInvalidPosition(null, "Invalid position type.");
    }

    @Test
    void attachRejectsPositionThatIsNotATreeNodeWithoutChangingTrees() {
        assertAttachRejectsInvalidPosition(() -> "outside", "Invalid position type.");
    }

    @Test
    void attachRejectsDefunctNodeWithoutChangingTrees() {
        LinkedBinaryTree.Node<String> removed = new LinkedBinaryTree.Node<>("removed", null, null, null);
        removed.setParent(removed);

        assertAttachRejectsInvalidPosition(removed, "Position is not longer available in the tree");
    }

    private void assertAttachRejectsInvalidPosition(Position<String> position, String expectedMessage) {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        LinkedBinaryTree<String> leftTree = new LinkedBinaryTree<>();
        Position<String> leftRoot = leftTree.addRoot("left");
        LinkedBinaryTree<String> rightTree = new LinkedBinaryTree<>();
        Position<String> rightRoot = rightTree.addRoot("right");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, () -> tree.attach(leftTree, rightTree, position));

        assertEquals(expectedMessage, exception.getMessage());
        assertSame(root, tree.root());
        assertNull(tree.parent(root));
        assertNull(tree.left(root));
        assertNull(tree.right(root));
        assertEquals(1, tree.size());
        assertSame(leftRoot, leftTree.root());
        assertNull(leftTree.parent(leftRoot));
        assertEquals(1, leftTree.size());
        assertSame(rightRoot, rightTree.root());
        assertNull(rightTree.parent(rightRoot));
        assertEquals(1, rightTree.size());
    }

    @Test
    void removeOnlyRootReturnsElementAndEmptiesTree() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");

        assertEquals("root", tree.remove(root));

        assertNull(tree.root());
        assertEquals(0, tree.size());
        assertTrue(tree.isEmpty());
    }

    @Test
    void removeLeftLeafDisconnectsItAndPreservesRightSibling() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> left = tree.addLeft(root, "left");
        Position<String> right = tree.addRight(root, "right");

        assertEquals("left", tree.remove(left));

        assertSame(root, tree.root());
        assertNull(tree.left(root));
        assertSame(right, tree.right(root));
        assertSame(root, tree.parent(right));
        assertEquals(2, tree.size());
        assertFalse(tree.isEmpty());
    }

    @Test
    void removeRightLeafDisconnectsItAndPreservesLeftSibling() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> left = tree.addLeft(root, "left");
        Position<String> right = tree.addRight(root, "right");

        assertEquals("right", tree.remove(right));

        assertSame(root, tree.root());
        assertNull(tree.right(root));
        assertSame(left, tree.left(root));
        assertSame(root, tree.parent(left));
        assertEquals(2, tree.size());
        assertFalse(tree.isEmpty());
    }

    @Test
    void removeRootWithLeftChildPromotesChildAndPreservesSubtree() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> child = tree.addLeft(root, "child");
        Position<String> grandchild = tree.addLeft(child, "grandchild");

        assertEquals("root", tree.remove(root));

        assertSame(child, tree.root());
        assertNull(tree.parent(child));
        assertSame(grandchild, tree.left(child));
        assertSame(child, tree.parent(grandchild));
        assertNull(tree.right(child));
        assertEquals(2, tree.size());
    }

    @Test
    void removeRootWithRightChildPromotesChildAndPreservesSubtree() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> child = tree.addRight(root, "child");
        Position<String> grandchild = tree.addLeft(child, "grandchild");

        assertEquals("root", tree.remove(root));

        assertSame(child, tree.root());
        assertNull(tree.parent(child));
        assertSame(grandchild, tree.left(child));
        assertSame(child, tree.parent(grandchild));
        assertNull(tree.right(child));
        assertEquals(2, tree.size());
    }

    @Test
    void removeLeftNodeWithLeftChildReconnectsChildAndPreservesSibling() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> removed = tree.addLeft(root, "removed");
        Position<String> sibling = tree.addRight(root, "sibling");
        Position<String> child = tree.addLeft(removed, "child");
        Position<String> grandchild = tree.addRight(child, "grandchild");

        assertEquals("removed", tree.remove(removed));

        assertSame(root, tree.root());
        assertSame(child, tree.left(root));
        assertSame(root, tree.parent(child));
        assertSame(sibling, tree.right(root));
        assertSame(root, tree.parent(sibling));
        assertSame(grandchild, tree.right(child));
        assertSame(child, tree.parent(grandchild));
        assertEquals(4, tree.size());
    }

    @Test
    void removeLeftNodeWithRightChildReconnectsChildAndPreservesSibling() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> removed = tree.addLeft(root, "removed");
        Position<String> sibling = tree.addRight(root, "sibling");
        Position<String> child = tree.addRight(removed, "child");
        Position<String> grandchild = tree.addRight(child, "grandchild");

        assertEquals("removed", tree.remove(removed));

        assertSame(root, tree.root());
        assertSame(child, tree.left(root));
        assertSame(root, tree.parent(child));
        assertSame(sibling, tree.right(root));
        assertSame(root, tree.parent(sibling));
        assertSame(grandchild, tree.right(child));
        assertSame(child, tree.parent(grandchild));
        assertEquals(4, tree.size());
    }

    @Test
    void removeRightNodeWithLeftChildReconnectsChildAndPreservesSibling() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> removed = tree.addRight(root, "removed");
        Position<String> sibling = tree.addLeft(root, "sibling");
        Position<String> child = tree.addLeft(removed, "child");
        Position<String> grandchild = tree.addRight(child, "grandchild");

        assertEquals("removed", tree.remove(removed));

        assertSame(root, tree.root());
        assertSame(child, tree.right(root));
        assertSame(root, tree.parent(child));
        assertSame(sibling, tree.left(root));
        assertSame(root, tree.parent(sibling));
        assertSame(grandchild, tree.right(child));
        assertSame(child, tree.parent(grandchild));
        assertEquals(4, tree.size());
    }

    @Test
    void removeRightNodeWithRightChildReconnectsChildAndPreservesSibling() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> removed = tree.addRight(root, "removed");
        Position<String> sibling = tree.addLeft(root, "sibling");
        Position<String> child = tree.addRight(removed, "child");
        Position<String> grandchild = tree.addRight(child, "grandchild");

        assertEquals("removed", tree.remove(removed));

        assertSame(root, tree.root());
        assertSame(child, tree.right(root));
        assertSame(root, tree.parent(child));
        assertSame(sibling, tree.left(root));
        assertSame(root, tree.parent(sibling));
        assertSame(grandchild, tree.right(child));
        assertSame(child, tree.parent(grandchild));
        assertEquals(4, tree.size());
    }

    @Test
    void removeRootWithTwoChildrenLeavesTreeUnchanged() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> left = tree.addLeft(root, "left");
        Position<String> right = tree.addRight(root, "right");
        int originalSize = tree.size();

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> tree.remove(root));

        assertEquals("Node has two children cannot be removed", exception.getMessage());
        assertSame(root, tree.root());
        assertEquals("root", root.getElement());
        assertSame(left, tree.left(root));
        assertSame(right, tree.right(root));
        assertSame(root, tree.parent(left));
        assertSame(root, tree.parent(right));
        assertNull(tree.parent(root));
        assertEquals(originalSize, tree.size());
    }

    @Test
    void removeNonRootNodeWithTwoChildrenLeavesTreeUnchanged() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> node = tree.addLeft(root, "node");
        Position<String> left = tree.addLeft(node, "left");
        Position<String> right = tree.addRight(node, "right");
        int originalSize = tree.size();

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> tree.remove(node));

        assertEquals("Node has two children cannot be removed", exception.getMessage());
        assertSame(root, tree.root());
        assertEquals("node", node.getElement());
        assertSame(left, tree.left(node));
        assertSame(right, tree.right(node));
        assertSame(node, tree.parent(left));
        assertSame(node, tree.parent(right));
        assertSame(root, tree.parent(node));
        assertSame(node, tree.left(root));
        assertEquals(originalSize, tree.size());
    }

    @Test
    void removeReturnsNullForNullElement() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> leaf = tree.addLeft(root, null);

        assertNull(tree.remove(leaf));

        assertSame(root, tree.root());
        assertNull(tree.left(root));
        assertEquals(1, tree.size());
    }

    @Test
    void removeInvalidatesPositionAndRejectsRepeatedRemovalWithoutChangingTree() {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");
        Position<String> removed = tree.addLeft(root, "removed");

        tree.remove(removed);

        assertThrows(IllegalArgumentException.class, () -> tree.remove(removed));
        assertThrows(IllegalArgumentException.class, () -> tree.validate(removed));
        assertSame(root, tree.root());
        assertNull(tree.left(root));
        assertEquals(1, tree.size());
    }

    @Test
    void removeRejectsNullPositionWithoutChangingTree() {
        assertRemoveRejectsInvalidPosition(null);
    }

    @Test
    void removeRejectsPositionThatIsNotATreeNodeWithoutChangingTree() {
        assertRemoveRejectsInvalidPosition(() -> "outside");
    }

    @Test
    void removeRejectsDefunctNodeWithoutChangingTree() {
        LinkedBinaryTree.Node<String> removed = new LinkedBinaryTree.Node<>("removed", null, null, null);
        removed.setParent(removed);

        assertRemoveRejectsInvalidPosition(removed);
    }

    private void assertRemoveRejectsInvalidPosition(Position<String> position) {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>();
        Position<String> root = tree.addRoot("root");

        assertThrows(IllegalArgumentException.class, () -> tree.remove(position));

        assertSame(root, tree.root());
        assertEquals("root", root.getElement());
        assertNull(tree.parent(root));
        assertNull(tree.left(root));
        assertNull(tree.right(root));
        assertEquals(1, tree.size());
    }
}
