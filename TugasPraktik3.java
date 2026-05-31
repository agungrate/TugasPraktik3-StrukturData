import java.util.*;

public class TugasPraktik3 {

    static Map<String, List<String>> graph = new LinkedHashMap<>();
    static Map<String, Integer> nilaiNode = new LinkedHashMap<>();

    public static void main(String[] args) {
        buatGraph();
        isiNilaiNode();

        String nodeAwal = "a0";
        int angkaDicari = 80;

        System.out.println("=== DATA NILAI SETIAP NODE ===");
        tampilkanNilaiNode();

        System.out.println("\n=== STRUKTUR GRAPH ===");
        tampilkanGraph();

        System.out.println("\n=== PENCARIAN ANGKA " + angkaDicari + " DENGAN DFS ===");
        dfs(nodeAwal, angkaDicari);

        System.out.println("\n=== PENCARIAN ANGKA " + angkaDicari + " DENGAN BFS ===");
        bfs(nodeAwal, angkaDicari);
    }

    static void buatGraph() {
        graph.put("a0", Arrays.asList("a1", "a2"));
        graph.put("a1", Arrays.asList("a3", "a4"));
        graph.put("a2", Arrays.asList("a5", "a6"));
        graph.put("a3", Arrays.asList("a7"));
        graph.put("a4", Arrays.asList("a8"));
        graph.put("a5", Arrays.asList("a9"));
        graph.put("a6", new ArrayList<>());
        graph.put("a7", new ArrayList<>());
        graph.put("a8", new ArrayList<>());
        graph.put("a9", new ArrayList<>());
    }

    static void isiNilaiNode() {
        nilaiNode.put("a0", 10);
        nilaiNode.put("a1", 20);
        nilaiNode.put("a2", 30);
        nilaiNode.put("a3", 40);
        nilaiNode.put("a4", 50);
        nilaiNode.put("a5", 60);
        nilaiNode.put("a6", 70);
        nilaiNode.put("a7", 80);
        nilaiNode.put("a8", 90);
        nilaiNode.put("a9", 100);
    }

    static void tampilkanNilaiNode() {
        for (String node : nilaiNode.keySet()) {
            System.out.println(node + " = " + nilaiNode.get(node));
        }
    }

    static void tampilkanGraph() {
        for (String node : graph.keySet()) {
            System.out.println(node + " terhubung ke " + graph.get(node));
        }
    }

    static void dfs(String nodeAwal, int angkaDicari) {
        Stack<String> stack = new Stack<>();
        Set<String> visited = new HashSet<>();

        stack.push(nodeAwal);

        while (!stack.isEmpty()) {
            String nodeSekarang = stack.pop();

            if (!visited.contains(nodeSekarang)) {
                visited.add(nodeSekarang);

                int nilai = nilaiNode.get(nodeSekarang);
                System.out.println("Mengunjungi " + nodeSekarang + " dengan nilai " + nilai);

                if (nilai == angkaDicari) {
                    System.out.println("Angka " + angkaDicari + " ditemukan pada node " + nodeSekarang + " menggunakan DFS.");
                    return;
                }

                List<String> tetangga = graph.get(nodeSekarang);

                for (int i = tetangga.size() - 1; i >= 0; i--) {
                    stack.push(tetangga.get(i));
                }
            }
        }

        System.out.println("Angka " + angkaDicari + " tidak ditemukan menggunakan DFS.");
    }

    static void bfs(String nodeAwal, int angkaDicari) {
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(nodeAwal);
        visited.add(nodeAwal);

        while (!queue.isEmpty()) {
            String nodeSekarang = queue.poll();

            int nilai = nilaiNode.get(nodeSekarang);
            System.out.println("Mengunjungi " + nodeSekarang + " dengan nilai " + nilai);

            if (nilai == angkaDicari) {
                System.out.println("Angka " + angkaDicari + " ditemukan pada node " + nodeSekarang + " menggunakan BFS.");
                return;
            }

            for (String tetangga : graph.get(nodeSekarang)) {
                if (!visited.contains(tetangga)) {
                    queue.add(tetangga);
                    visited.add(tetangga);
                }
            }
        }

        System.out.println("Angka " + angkaDicari + " tidak ditemukan menggunakan BFS.");
    }
}