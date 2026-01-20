public class FloydWarshallKampus {
    // Gunakan nilai besar untuk merepresentasikan Infinity (tidak terhubung)
    final static int INF = 9999; 

    public void solve(int graph[][], int V) {
        int[][] dist = new int[V][V];
        int i, j, k;

        // Bentuk matriks jarak awal
        for (i = 0; i < V; i++) {
            for (j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        // Jalankan Floyd Warshall
        // Mencari jalur terpendek melalui vertex k sebagai perantara
        for (k = 0; k < V; k++) {
            for (i = 0; i < V; i++) {
                for (j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        // Tampilkan hasil jarak terpendek
        cetakHasil(dist, V);
    }

    void cetakHasil(int dist[][], int V) {
        String[] gedung = {"A", "B", "C", "D", "E"};
        System.out.println("Matriks Jarak Terpendek Antar Gedung:");
        System.out.print("\t");
        for (String g : gedung) System.out.print(g + "\t");
        System.out.println("\n-------------------------------------------");

        for (int i = 0; i < V; i++) {
            System.out.print(gedung[i] + " |\t");
            for (int j = 0; j < V; j++) {
                if (dist[i][j] == INF)
                    System.out.print("INF\t");
                else
                    System.out.print(dist[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        FloydWarshallKampus fw = new FloydWarshallKampus();
        int V = 5;

        // Matriks jarak berdasarkan imajinasi (0 jika ke diri sendiri)
        int[][] graph = {
            {0,   4,   2,   INF, INF}, // A
            {INF, 0,   3,   2,   3},   // B
            {INF, 1,   0,   4,   5},   // C
            {INF, INF, INF, 0,   INF}, // D
            {INF, INF, INF, 1,   0}    // E
        };

        fw.solve(graph, V);
    }
}