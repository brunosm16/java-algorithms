package dev.datastructures.trees;

import dev.list.Position;

import java.util.Iterator;

public class LinkedBinaryTree<E> extends AbstractBinaryTree<E> {
    protected static class Node<E> implements Position<E> {
        private E element;
        private Node<E> left;
        private Node<E> right;
        private Node<E> parent;

        public Node(E el, Node<E> parentNode, Node<E> leftChild, Node<E> rightChild) {
            element = el;
            parent = parentNode;
            left = leftChild;
            right = rightChild;
        }

        @Override
        public E getElement() throws IllegalStateException {
            return element;
        }

        public void setElement(E element) {
            this.element = element;
        }

        public Node<E> getParent() {
            return parent;
        }

        public void setParent(Node<E> parent) {
            this.parent = parent;
        }

        public Node<E> getLeft() {
            return left;
        }

        public void setLeft(Node<E> left) {
            this.left = left;
        }

        public Node<E> getRight() {
            return right;
        }

        public void setRight(Node<E> right) {
            this.right = right;
        }

        protected Node<E> createNode(E e, Node<E> parent, Node<E> left, Node<E> right) {
            return new Node<>(e, parent, left, right);
        }
    }

    protected Node<E> root = null;

    private int size = 0;

    public LinkedBinaryTree() {
    }

    protected Node<E> validate(Position<E> pos) throws IllegalArgumentException {
        if (!(pos instanceof Node<E> node)) {
            throw new IllegalArgumentException("Invalid position type.");
        }

        // Defunct node, marked as deleted.
        if (node.getParent() == node) {
            throw new IllegalArgumentException("Position is not longer available in the tree");
        }

        return node;
    }


    @Override
    public Position<E> left(Position<E> p) throws IllegalArgumentException {
        Node<E> node = validate(p);
        return node.getLeft();
    }

    @Override
    public Position<E> right(Position<E> p) throws IllegalArgumentException {
        Node<E> node = validate(p);
        return node.getRight();
    }

    // TODO: Create unit tests
    @Override
    public Position<E> root() {
        return root;
    }

    @Override
    public Position<E> parent(Position<E> p) throws IllegalArgumentException {
        Node<E> node = validate(p);
        return node.getParent();
    }

    // TODO: Create unit tests
    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<E> iterator() {
        return null;
    }

    @Override
    public Iterable<Position<E>> positions() {
        return null;
    }

    public Position<E> addRoot(E element) throws IllegalStateException {
        if (!isEmpty()) {
            throw new IllegalStateException("Tree is not empty, root cannot be added.");
        }

        root = new Node<>(element, null, null, null);
        size = 1;

        return root;
    }

    public Position<E> addLeft(Position<E> p, E element) throws IllegalStateException {
        Node<E> parent = validate(p);

        if (parent.getLeft() != null) {
            throw new IllegalStateException("Position p already has a left child");
        }

        Node<E> newNode = new Node<>(element, parent, null, null);

        parent.setLeft(newNode);

        size++;

        return newNode;
    }

    public Position<E> addRight(Position<E> p, E element) throws IllegalStateException {
        Node<E> parent = validate(p);

        if (parent.getRight() != null) {
            throw new IllegalStateException("Position p already has a right child");
        }

        Node<E> newNode = new Node<>(element, parent, null, null);

        parent.setRight(newNode);

        size++;

        return newNode;
    }

    public E set(Position<E> p, E el) {
        Node<E> elementNode = validate(p);

        E replaced = elementNode.getElement();

        elementNode.setElement(el);

        return replaced;
    }

    public void attach(LinkedBinaryTree<E> t1, LinkedBinaryTree<E> t2, Position<E> p) throws IllegalStateException {
        Node<E> parent = validate(p);

        if (isInternal(parent)) {
            throw new IllegalStateException("Node to attach must be a leaf.");
        }

        size += t1.size() + t2.size();

        if (!t1.isEmpty()) {
            t1.root.setParent(parent);
            parent.setLeft(t1.root);
            t1.root = null;
            t1.size = 0;
        }

        if (!t2.isEmpty()) {
            t2.root.setParent(parent);
            parent.setRight(t2.root);
            t2.root = null;
            t2.size = 0;
        }
    }

    public E remove(Position<E> p) throws IllegalStateException {
        Node<E> node = validate(p);

        if (numChildren(p) == 2) {
            throw new IllegalStateException("Node has two children cannot be removed");
        }

        Node<E> firstChild = node.getLeft() != null ? node.getLeft() : node.getRight();

        if (firstChild != null) {
            firstChild.setParent(node.getParent());
        }

        if (node == root) {
            root = firstChild;
        } else {
            Node<E> parent = node.getParent();

            if (node == parent.getLeft()) {
                parent.setLeft(firstChild);
            } else {
                parent.setRight(firstChild);
            }
        }

        E removedElement = node.getElement();

        node.setElement(null);
        node.setParent(node);
        node.setLeft(null);
        node.setRight(null);
        size--;

        return removedElement;
    }
}
