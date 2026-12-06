package org.example;

public class Main {
    public static void main(String[] args) {
        TrackBST bst = new TrackBST();

        System.out.println("=== Добавление треков ===");
        bst.insert(new Track(50, "Bohemian Rhapsody", "Queen"));
        bst.insert(new Track(30, "Imagine", "John Lennon"));
        bst.insert(new Track(70, "Stairway to Heaven", "Led Zeppelin"));
        bst.insert(new Track(20, "Hey Jude", "The Beatles"));
        bst.insert(new Track(40, "Hotel California", "Eagles"));
        bst.insert(new Track(60, "Smells Like Teen Spirit", "Nirvana"));
        bst.insert(new Track(80, "Billie Jean", "Michael Jackson"));

        System.out.println("\n=== Структура дерева ===");
        bst.printTree();

        System.out.println("=== Level-Order обход (BFS) ===");
        bst.levelOrderTraversal();

        System.out.println("=== In-Order обход (сортировка по ID) ===");
        bst.inOrderTraversal();

        // ---------- Новое: Pre-Order ----------
        System.out.println("=== Pre-Order обход ===");
        bst.preOrderTraversal();

        // ---------- Новое: Валидация BST ----------
        System.out.println("=== Проверка валидности BST ===");
        System.out.println("Дерево является корректным BST: " + bst.isValidBST());

        System.out.println("\n=== Поиск трека с ID = 40 ===");
        Track found = bst.search(40);
        if (found != null) {
            System.out.println("Найден: " + found);
        } else {
            System.out.println("Не найден");
        }

        System.out.println("\n=== Поиск несуществующего трека с ID = 100 ===");
        Track notFound = bst.search(100);
        if (notFound != null) {
            System.out.println("Найден: " + notFound);
        } else {
            System.out.println("Трек с ID 100 не найден");
        }

        System.out.println("\n=== Удаление трека с ID = 20 (лист) ===");
        bst.delete(20);
        bst.printTree();
        bst.inOrderTraversal();
        System.out.println("Валидность BST после удаления: " + bst.isValidBST());

        System.out.println("=== Удаление трека с ID = 30 (один потомок) ===");
        bst.delete(30);
        bst.printTree();
        bst.inOrderTraversal();
        System.out.println("Валидность BST после удаления: " + bst.isValidBST());

        System.out.println("=== Удаление трека с ID = 50 (два потомка) ===");
        bst.delete(50);
        bst.printTree();
        bst.inOrderTraversal();
        System.out.println("Валидность BST после удаления: " + bst.isValidBST());

        System.out.println("=== Высота дерева ===");
        System.out.println("Высота: " + bst.height());
    }
}