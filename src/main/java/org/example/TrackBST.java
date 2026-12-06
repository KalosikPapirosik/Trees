package org.example;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class TrackBST {
    private TreeNode root;

    public TrackBST() {
        this.root = null;
    }

    // ---------- Вставка ----------
    public void insert(Track track) {
        TreeNode newNode = new TreeNode(track);

        if (root == null) {
            root = newNode;
            return;
        }

        TreeNode current = root;
        TreeNode parent = null;

        while (current != null) {
            parent = current;
            if (track.getId() < current.data.getId()) {
                current = current.left;
            } else if (track.getId() > current.data.getId()) {
                current = current.right;
            } else {
                System.out.println("Трек с id " + track.getId() + " уже есть!");
                return;
            }
        }

        if (track.getId() < parent.data.getId()) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }
    }

    // ---------- Поиск ----------
    public Track search(int id) {
        TreeNode current = root;
        while (current != null) {
            if (id == current.data.getId()) {
                return current.data;
            } else if (id < current.data.getId()) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    // ---------- Удаление ----------
    public boolean delete(int id) {
        TreeNode current = root;
        TreeNode parent = null;
        boolean isLeftChild = false;

        while (current != null && current.data.getId() != id) {
            parent = current;
            if (id < current.data.getId()) {
                current = current.left;
                isLeftChild = true;
            } else {
                current = current.right;
                isLeftChild = false;
            }
        }

        if (current == null) {
            return false;
        }

        if (current.left == null && current.right == null) {
            if (current == root) {
                root = null;
            } else if (isLeftChild) {
                parent.left = null;
            } else {
                parent.right = null;
            }
        } else if (current.left == null) {
            if (current == root) {
                root = current.right;
            } else if (isLeftChild) {
                parent.left = current.right;
            } else {
                parent.right = current.right;
            }
        } else if (current.right == null) {
            if (current == root) {
                root = current.left;
            } else if (isLeftChild) {
                parent.left = current.left;
            } else {
                parent.right = current.left;
            }
        } else {
            TreeNode successor = findMin(current.right);
            current.data = successor.data;
            current.right = deleteNode(current.right, successor.data.getId());
        }
        return true;
    }

    private TreeNode findMin(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private TreeNode deleteNode(TreeNode node, int id) {
        if (node == null) return null;

        if (id < node.data.getId()) {
            node.left = deleteNode(node.left, id);
        } else if (id > node.data.getId()) {
            node.right = deleteNode(node.right, id);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            TreeNode minNode = findMin(node.right);
            node.data = minNode.data;
            node.right = deleteNode(node.right, minNode.data.getId());
        }
        return node;
    }

    // ---------- In-Order (уже был) ----------
    public void inOrderTraversal() {
        if (root == null) {
            System.out.println("Дерево пустое");
            return;
        }

        System.out.println("In-Order Traversal (Sorted by ID):");

        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            System.out.println(current.data);
            current = current.right;
        }
        System.out.println();
    }

    // ==================== ЗАДАНИЕ 2: Pre-Order (итеративно) ====================
    public void preOrderTraversal() {
        if (root == null) {
            System.out.println("Дерево пустое");
            return;
        }

        System.out.println("Pre-Order Traversal:");

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            System.out.println(current.data);

            // Сначала правый, потом левый — чтобы левый обработался первым
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
        }
        System.out.println();
    }

    // ==================== ЗАДАНИЕ 1: Валидация BST (итеративно) ====================
    public boolean isValidBST() {
        if (root == null) {
            return true;
        }

        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        Integer prev = null;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();

            if (prev != null && current.data.getId() <= prev) {
                return false;
            }
            prev = current.data.getId();

            current = current.right;
        }
        return true;
    }

    // ---------- BFS / Level-Order ----------
    public void levelOrderTraversal() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }

        System.out.println("Level-Order Traversal (BFS):");
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            System.out.println(current.data);

            if (current.left != null) queue.offer(current.left);
            if (current.right != null) queue.offer(current.right);
        }
        System.out.println();
    }

    // ---------- Высота ----------
    public int height() {
        return heightHelper(root);
    }

    private int heightHelper(TreeNode node) {
        if (node == null) {
            return -1;
        }
        int leftHeight = heightHelper(node.left);
        int rightHeight = heightHelper(node.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    // ---------- Печать структуры ----------
    public void printTree() {
        if (root == null) {
            System.out.println("Дерево пустое");
            return;
        }
        printTreeHelper(root, "", false);
        System.out.println();
    }

    private void printTreeHelper(TreeNode node, String prefix, boolean isLeft) {
        if (node == null) {
            return;
        }
        if (node.right != null) {
            printTreeHelper(node.right, prefix + (isLeft ? "|  " : "  "), false);
        }
        System.out.println(prefix + (isLeft ? "|  " : "|  ") + node.data.getId());
        if (node.left != null) {
            printTreeHelper(node.left, prefix + (isLeft ? "  " : "|  "), true);
        }
    }
}
