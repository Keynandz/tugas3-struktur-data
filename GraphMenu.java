import java.util.*;

// TUGAS 3 STRUKTUR DATA
// NAMA  : ANANDA PURNOMO
// NIM   : 052714972
public class GraphMenu {
    
    static final String[] LABEL = {"a1", "a2", "a3", "a4", "a5", "a6", "a7", "a8"};
    static final int[] VALUE = {10, 23, 5, 7, 15, 3, 9, 21};
    static List<Integer>[] adj;

    @SuppressWarnings("unchecked")
    static void initGraph() {
        adj = new ArrayList[8];
        for (int i = 0; i < 8; i++) adj[i] = new ArrayList<>();

        adj[0].add(1); adj[0].add(2);
        adj[1].add(3); adj[1].add(4);
        adj[2].add(5);
        adj[3].add(6);
        adj[4].add(6); adj[4].add(7);
        adj[5].add(7);
    }

    static boolean[] visited;
    static Deque<Integer> stack;

    static boolean dfs(int u, int target) {
        stack.push(u);
        System.out.println("Stack: " + stackLabels());
        System.out.println("Mengunjungi " + LABEL[u] + " (value=" + VALUE[u] + ")");

        if (VALUE[u] == target) {
            System.out.println("\n=== DITEMUKAN di " + LABEL[u] + " ===");
            return true;
        }

        visited[u] = true;
        
        for (int v : adj[u]) {
            if (!visited[v]) {
                if (dfs(v, target)) return true;
            }
        }

        stack.pop();
        return false;
    }

    static String stackLabels() {
        StringBuilder s = new StringBuilder();
        for (int i : stack) s.append(LABEL[i]).append(" ");
        return s.toString();
    }

    static void bfs(int start, int target) {
        boolean[] vis = new boolean[8];
        Queue<Integer> q = new LinkedList<>();

        q.add(start);
        vis[start] = true;

        while (!q.isEmpty()) {
            int u = q.poll();
            System.out.println("Mengunjungi " + LABEL[u] + " (value=" + VALUE[u] + ")");

            if (VALUE[u] == target) {
                System.out.println("\n=== DITEMUKAN di " + LABEL[u] + " ===");
                return;
            }

            for (int v : adj[u]) {
                if (!vis[v]) {
                    q.add(v);
                    vis[v] = true;
                }
            }
        }

        System.out.println("\nNilai TIDAK DITEMUKAN.");
    }

    public static void main(String[] args) {
        initGraph();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENU PENCARIAN GRAF ===");
            System.out.println("1. Depth-First Search (DFS)");
            System.out.println("2. Breadth-First Search (BFS)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu (1-3): ");
            int choice = sc.nextInt();

            if (choice == 3) {
                System.out.println("Keluar dari program.");
                break;
            }

            System.out.print("Masukkan nilai target yang dicari: ");
            int target = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    visited = new boolean[8];
                    stack = new ArrayDeque<>();
                    System.out.println("\n--- DFS Dimulai ---");
                    if (!dfs(0, target)) {
                        System.out.println("\nNilai TIDAK DITEMUKAN.");
                    }
                }
                case 2 -> {
                    System.out.println("\n--- BFS Dimulai ---");
                    bfs(0, target);
                }
                default -> System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }
}
