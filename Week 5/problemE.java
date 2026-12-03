import java.io.*;
import java.util.*;
public class problemE{
    public static int[] prev;
    public static int[] distance;
    public static boolean[] visited;
    public static int[] ans;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        
        st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 1; i <= n; i++){
            arr[i] = new ArrayList<>();
        }

        int inputs = n -1;
        while(0<inputs--){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }
        bfs(arr, r, n);
        int q = Integer.parseInt(bf.readLine());
        ans = new int[n+1];
        while(0<q--){
            //main task
            int x = Integer.parseInt(bf.readLine());
            pw.println(dfs(arr, x));
        }
        pw.flush();
    }
    public static int dfs(ArrayList<Integer>[] arr, int x){
        if(ans[x] > 0) return ans[x];
        int count = 1;
        for(int i = 0; i < arr[x].size(); i++){
            int neighbour = arr[x].get(i);
            if(distance[neighbour]>distance[x]){
                count += dfs(arr, neighbour);    //important
            }
        }
        ans[x] = count;
        return count;
    }
    public static void bfs(ArrayList<Integer>[] arr, int s, int n){
        Queue<Integer> q = new ArrayDeque<>();
        visited = new boolean[n+1];
        visited[s] = true;
        prev = new int[n+1];
        prev[s] = -1;
        distance = new int[n+1];
        distance[s] = 0;

        q.offer(s);
        while(q.isEmpty() == false){
            int node = q.poll();
            for(int i = 0; i < arr[node].size(); i++){
                int neighbour = arr[node].get(i);
                if(visited[neighbour] == false){
                    visited[neighbour] = true;
                    prev[neighbour] = node;
                    distance[neighbour] = distance[node] + 1;
                    q.offer(neighbour);
                }
            }
        }
    }
}