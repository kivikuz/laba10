import java.util.*;
public class Main {
    static class Node {
        int vertex;
        Node next;

        Node(int vertex){
            this.vertex = vertex;
            this.next = null;
        }
    }

    public static void addEdgeSorted(Node[] adjList, int src, int dest) {
        Node newNode = new Node(dest);

        if (adjList[src] == null || adjList[src].vertex > dest) {
            newNode.next = adjList[src];
            adjList[src] = newNode;
        } else {
            Node current = adjList[src];
            while (current.next != null && current.next.vertex < dest) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    public static int[][] generateMatrix(int n, Random random) {
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                matrix[i][j] = random.nextInt(2);
                matrix[j][i] = matrix[i][j];
            }
        }
        return matrix;
    }

    public static void printMatrix(int[][] matrix) {
        int n = matrix.length;

        System.out.print("   ");
        for (int j = 0; j < n; j++) {
            System.out.printf("%2d ", j + 1);
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("%2d ", i + 1);
            for (int j = 0; j < n; j++) {
                System.out.printf("%2d ", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static Node[] createAdjList(int[][] matrix) {
        int n = matrix.length;
        Node[] adjList = new Node[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    addEdgeSorted(adjList, i, j);
                }
            }
        }
        return adjList;
    }

    public static void printAdjList(Node[] adjList) {
        System.out.println("\nСписки смежности:");
        for (int i = 0; i < adjList.length; i++) {
            System.out.print("Вершина " + (i + 1) + ": ");
            Node current = adjList[i];
            while (current != null) {
                System.out.print((current.vertex + 1) + " ");
                current = current.next;
            }
            System.out.println();
        }
    }

    public static int[] findDistancesBFSMatrix(int start, int[][] matrix) {
        int n = matrix.length;
        int[] distances = new int[n];
        Arrays.fill(distances, -1);
        Queue<Integer> queue = new LinkedList<>();

        distances[start] = 0;
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            for (int i = 0; i < n; i++) {
                if (matrix[current][i] == 1 && distances[i] == -1) {
                    distances[i] = distances[current] + 1;
                    queue.add(i);
                }
            }
        }
        return distances;
    }

    public static int[] findDistancesBFSList(int start, Node[] adjList) {
        int n = adjList.length;
        int[] distances = new int[n];
        Arrays.fill(distances, -1);
        Queue<Integer> queue = new LinkedList<>();

        distances[start] = 0;
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            Node neighbor = adjList[current];
            while (neighbor != null) {
                if (distances[neighbor.vertex] == -1) {
                    distances[neighbor.vertex] = distances[current] + 1;
                    queue.add(neighbor.vertex);
                }
                neighbor = neighbor.next;
            }
        }
        return distances;
    }

    public static int[] findDistancesDFSMatrix(int start, int[][] matrix) {
        int n = matrix.length;
        int[] distances = new int[n];
        Arrays.fill(distances, -1);
        Stack<Integer> stack = new Stack<>();

        distances[start] = 0;
        stack.push(start);

        while (!stack.isEmpty()) {
            int current = stack.pop();

            for (int i = 0; i < n; i++) {
                if (matrix[current][i] == 1 && distances[i] == -1) {
                    distances[i] = distances[current] + 1;
                    stack.push(i);
                }
            }
        }
        return distances;
    }

    public static int[] findDistancesDFSList(int start, Node[] adjList) {
        int n = adjList.length;
        int[] distances = new int[n];
        Arrays.fill(distances, -1);
        Stack<Integer> stack = new Stack<>();

        distances[start] = 0;
        stack.push(start);

        while (!stack.isEmpty()) {
            int current = stack.pop();

            Node neighbor = adjList[current];
            while (neighbor != null) {
                if (distances[neighbor.vertex] == -1) {
                    distances[neighbor.vertex] = distances[current] + 1;
                    stack.push(neighbor.vertex);
                }
                neighbor = neighbor.next;
            }
        }
        return distances;
    }

    public static void printDistances(int[] distances, int startVertex) {
        System.out.print("Расстояния от вершины " + (startVertex + 1) + ": ");
        for (int i = 0; i < distances.length; i++) {
            System.out.print("[" + (i + 1) + "]=");
            if (distances[i] == -1) {
                System.out.print("∞ ");
            } else {
                System.out.print(distances[i] + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введите количество вершин: ");
        int n = scanner.nextInt();

        int[][] matrix = generateMatrix(n, random);
        System.out.println("\nМатрица смежности:");
        printMatrix(matrix);

        Node[] adjList = createAdjList(matrix);
        printAdjList(adjList);

        System.out.print("\nВведите стартовую вершину для поиска расстояний (1-" + n + "): ");
        int startVertex = scanner.nextInt() - 1;

        System.out.println("\n=== РЕЗУЛЬТАТЫ ПОИСКА РАССТОЯНИЙ ===");

        int[] distancesBFSMatrix = findDistancesBFSMatrix(startVertex, matrix);
        System.out.println("\n1. BFS через матрицу смежности:");
        printDistances(distancesBFSMatrix, startVertex);

        int[] distancesBFSList = findDistancesBFSList(startVertex, adjList);
        System.out.println("\n2. BFS через списки смежности:");
        printDistances(distancesBFSList, startVertex);

        int[] distancesDFSMatrix = findDistancesDFSMatrix(startVertex, matrix);
        System.out.println("\n3. DFS через матрицу смежности:");
        printDistances(distancesDFSMatrix, startVertex);

        int[] distancesDFSList = findDistancesDFSList(startVertex, adjList);
        System.out.println("\n4. DFS через списки смежности:");
        printDistances(distancesDFSList, startVertex);

        scanner.close();
    }
}