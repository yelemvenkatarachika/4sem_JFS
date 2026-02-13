public class Sink1 {
    public static void main(String[] args) {
        int[][] adj_matrix = {
            {0, 1, 1, 0, 1},
            {0, 0, 0, 1, 0},
            {0, 0, 0, 1, 1},
            {0, 0, 0, 0, 0}, // sink
            {0, 0, 0, 0, 0}  // sink
        };

        for (int i = 0; i < adj_matrix.length; i++) {
            int zero_b = 0;

            for (int j = 0; j < adj_matrix[i].length; j++) {
                if (adj_matrix[i][j] == 0) {
                    zero_b++;
                }
            }

            if (zero_b == adj_matrix.length) {
                System.out.println("Node " + i + " is a sink node.");
            }
        }
    }
}
