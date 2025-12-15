import java.util.*;

public class CableUnwrap {
    static final int[] dx = {-1, 0, 1, 0};
    static final int[] dy = {0, 1, 0, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        sc.nextLine();                     // consume newline

        char[][] G = new char[N][M];
        for (int i = 0; i < N; i++) {
            String line = sc.nextLine();
            for (int j = 0; j < M; j++)
                G[i][j] = line.charAt(j);
        }

        /* ---------- find all rod components ---------- */
        boolean[][] vis = new boolean[N][M];
        List<List<int[]>> components = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (G[i][j] == 'R' && !vis[i][j]) {
                    List<int[]> comp = new ArrayList<>();
                    dfs(i, j, G, vis, comp);
                    components.add(comp);
                }
            }
        }

        /* ---------- for each component find its crossing with cable ---------- */
        int needFlip = 0;

        for (List<int[]> comp : components) {
            char crossChar = '.';                 // will hold the grid char at crossing
            for (int[] p : comp) {
                int x = p[0], y = p[1];
                if (G[x][y] == 'C' || G[x][y] == 'R') {   // crossing cell
                    crossChar = G[x][y];
                    break;
                }
            }
            // every rod must cross the cable exactly once
            if (crossChar == '.') {
                // impossible – cable never touches this rod
                System.out.println(0);   // or treat as 0, problem guarantees validity
                return;
            }
            if (crossChar == 'R')          // rod above cable → need switch
                needFlip++;
        }

        System.out.println(needFlip);
    }

    /* DFS to collect one connected component of 'R' cells */
    static void dfs(int x, int y, char[][] G, boolean[][] vis, List<int[]> comp) {
        int n = G.length, m = G[0].length;
        Stack<int[]> st = new Stack<>();
        st.push(new int[]{x, y});
        vis[x][y] = true;
        comp.add(new int[]{x, y});

        while (!st.isEmpty()) {
            int[] cur = st.pop();
            int cx = cur[0], cy = cur[1];
            for (int d = 0; d < 4; d++) {
                int nx = cx + dx[d];
                int ny = cy + dy[d];
                if (nx >= 0 && nx < n && ny >= 0 && ny < m
                        && G[nx][ny] == 'R' && !vis[nx][ny]) {
                    vis[nx][ny] = true;
                    comp.add(new int[]{nx, ny});
                    st.push(new int[]{nx, ny});
                }
            }
        }
    }
}