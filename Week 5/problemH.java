import java.io.*;
import java.util.*;

public class problemH{
    public static boolean[][] visited;
    public static char[][] matrix;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int r = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());

        matrix = new char[r][h];
        visited = new boolean[r][h];
        int tests = 0;
        while(tests<r){
            String input = bf.readLine();
            for(int i = 0; i < h; i++){
                matrix[tests][i] = input.charAt(i);
            }
            tests++;
        }
        
        //main
        int maxSum = 0;
        for(int i = 0; i < r; i++){
            for(int j = 0; j < h; j++){
                if(visited[i][j] == false && matrix[i][j] != '#'){
                    int curSum = bfs(i, j);
                    if(curSum>maxSum) maxSum = curSum;
                }
            }
        }
        pw.println(maxSum);
        pw.flush();
    }
    public static int bfs(int i, int j){
        visited[i][j] = true;
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{i, j});

        int diamondCount = 0;
        while(q.isEmpty() == false){
            int[] node = q.poll();
            int x = node[0];
            int y = node[1];
            if(matrix[x][y] == 'D') diamondCount++;

            if(x>0 && visited[x-1][y] == false && matrix[x-1][y] != '#'){
                visited[x-1][y] = true;
                q.add(new int[]{x-1, y});
            }
            if(y>0 && visited[x][y-1] == false && matrix[x][y-1] != '#'){
                visited[x][y-1] = true;
                q.add(new int[]{x, y-1});
            }
            if(x<matrix.length-1 && visited[x+1][y] == false && matrix[x+1][y] != '#'){
                visited[x+1][y] = true;
                q.add(new int[]{x+1, y});
            }
            if(y<matrix[0].length-1 && visited[x][y+1] == false && matrix[x][y+1] != '#'){
                visited[x][y+1] = true;
                q.add(new int[]{x, y+1});
            }
        }
        return diamondCount;
    }
}