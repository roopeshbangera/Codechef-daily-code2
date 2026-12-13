.import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt(); 

        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();

            if ((A < 0 || B < 0 || C < 0) &&
                (A > 0 || B > 0 || C > 0)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}

// 2nd problem
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] arr = new int[n][m];
        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();

                if (arr[i][j] == 2) {
                    q.add(new int[]{i, j, 0});
                } else if (arr[i][j] == 1) {
                    fresh++;
                }
            }
        }

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        int minutes = 0;

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            int x = curr[0];
            int y = curr[1];
            int time = curr[2];

            minutes = Math.max(minutes, time);

            for (int k = 0; k < 4; k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx >= 0 && nx < n && ny >= 0 && ny < m
                    && arr[nx][ny] == 1) {

                    arr[nx][ny] = 2;
                    fresh--;

                    q.add(new int[]{nx, ny, time + 1});
                }
            }
        }

        if (fresh > 0) {
            System.out.println(-1);
        } else {
            System.out.println(minutes);
        }

        sc.close();
    }
}