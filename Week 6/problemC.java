import java.io.*;
import java.util.*;
public class problemC{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        int N = Integer.parseInt(bf.readLine());

        st = new StringTokenizer(bf.readLine());
        int x1 = Integer.parseInt(st.nextToken());
        int y1 = Integer.parseInt(st.nextToken());
        int x2 = Integer.parseInt(st.nextToken());
        int y2 = Integer.parseInt(st.nextToken());

        int[][] arr = new int[N+1][N+1];
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[0].length; j++){
                arr[i][j] = -1;
            }
        }

        int[] Xco = {1, 1, -1, -1, 2, 2, -2, -2};
        int[] Yco = {2, -2, 2, -2, 1, -1, 1, -1};

        Queue<int[]> q = new ArrayDeque<>();
        arr[x1][y1] = 0;
        q.offer(new int[]{x1, y1});

        while(q.isEmpty() == false){
            int[] node = q.poll();
            int x = node[0];
            int y = node[1];

            if(x == x2 && y == y2) break;

            for(int i = 0; i < 8; i++){
                int curX = x + Xco[i];
                int curY = y + Yco[i];
            
                if(curX < 1 || curY < 1 || curX > N || curY > N) continue;
                if(arr[curX][curY] != -1) continue;

                arr[curX][curY] = arr[x][y] + 1;
                q.offer(new int[]{curX, curY});
            }
        }

        pw.println(arr[x2][y2]);
        pw.flush();
    }
}