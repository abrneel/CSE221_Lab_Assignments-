import java.io.*;
import java.util.*;
public class A{
    public static boolean[] visited;
    public static PrintWriter pw;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        visited = new boolean[n+1];
        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 1; i < arr.length; i++){
            arr[i] = new ArrayList<>();
        }

        while(0<m--){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }
        bfs(arr, 1);
    }
    public static void bfs(ArrayList<Integer>[] arr, int s){
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(s);
        visited[s] = true;
        
        while(q.isEmpty() == false){
            int node = q.poll();
            pw.print(node + " ");
            for(int i = 0; i < arr[node].size(); i++){
                int neighbour = arr[node].get(i);
                if(visited[neighbour] == false){
                    visited[neighbour] = true;
                    q.offer(neighbour);
                }
            }
        }
        pw.flush();
    }
}