import java.io.*;
import java.util.*;

public class H{
    public static boolean[][] visited;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int r = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());

        char[][] arr = new char[r][h];
        for(int i = 0; i < r; i++){
            String input = bf.readLine();
            for(int j = 0; j < h; j++){
                char temp = input.charAt(j);
                arr[i][j] = temp;
            }
        }
        int maxSum = 0;
        visited = new boolean[r][h];
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[0].length; j++){
                if(visited[i][j] == false && arr[i][j] != '#'){
                    int curSum = bfs(arr, i, j);
                    if(curSum>maxSum) maxSum = curSum;
                }
            }
        }
        pw.println(maxSum);
        pw.flush();
    }
    public static int bfs(char[][] arr, int i, int j){
        Queue<int[]> q = new ArrayDeque<>();
        visited[i][j] = true;
        q.offer(new int[]{i, j});
        int count = 0;
        while(q.isEmpty() == false){
            int[] node = q.poll();
            int x = node[0];
            int y = node[1];
                if(arr[x][y] == 'D') count++;
                //now explore the neighbours if explorable 

                if(x>0 && visited[x-1][y] == false && arr[x-1][y] != '#'){
                    q.offer(new int[]{x-1, y});
                    visited[x-1][y] = true;
                }
                if(y>0 && visited[x][y-1] == false && arr[x][y-1] != '#'){
                    visited[x][y-1] = true;
                    q.add(new int[]{x, y-1});
                }
                if(x<arr.length-1 && visited[x+1][y] == false && arr[x+1][y] != '#'){
                    visited[x+1][y] = true;
                    q.add(new int[]{x+1, y});
                }
                if(y<arr[0].length-1 && visited[x][y+1] == false && arr[x][y+1] != '#'){
                    visited[x][y+1] = true;
                    q.add(new int[]{x, y+1});
                }
        }
        return count;
    }
}