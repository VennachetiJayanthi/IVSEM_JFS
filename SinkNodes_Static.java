public class SinkNodes_Static {
    public static void main(String[] args) {

        int graph[][] = {
            {0, 1, 1, 0, 1},
            {0, 0, 0, 1, 0},
            {0, 0, 0, 1, 1},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0}
        };

        int n = graph.length;
        int sink_ctr = 0;

        for (int i = 0; i < n; i++) {

            int zero_ctr = 0;

            // Check entire row first
            for (int j = 0; j < n; j++) {
                if (graph[i][j] == 0) {
                    zero_ctr++;
                }
            }

            // Check sink condition AFTER row loop
            if (zero_ctr == n) {
                System.out.println("Sink node = " + (char)(65 + i));
                sink_ctr++;
            }
        }

        System.out.println("Number of sink nodes = " + sink_ctr);
    }
}
