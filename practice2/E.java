import java.io.*;
import java.util.*;
public class E{
    static boolean[] visited;
    static int[] distance;
    static int[] prev;
    static int[] ans;
    static PrintWriter pw;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        pw = new PrintWriter(System.out);
        StringTokenizer st;
        
        st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 1; i < arr.length; i++){
            arr[i] = new ArrayList<>();
        }
        for(int i = 0; i < (n-1); i++){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        visited = new boolean[n+1];
        prev = new int[n+1];
        distance = new int[n+1];
        ans = new int[n+1];
        bfs(arr, r);
        int q = Integer.parseInt(bf.readLine());
        while(0<q--){
            //main part
            int x = Integer.parseInt(bf.readLine());
            pw.println(dfs(arr, x));
        }
        pw.flush();
    }
    public static int dfs(ArrayList<Integer>[] arr, int x){
        if(ans[x] != 0) return ans[x];
        
        int count = 1;
        for(int i = 0; i < arr[x].size(); i++){
            int neighbour = arr[x].get(i);
            if(distance[neighbour] > distance[x]){
                count += dfs(arr, neighbour);
            }
        }
        ans[x] = count;
        return count;
    }
    public static void bfs(ArrayList<Integer>[] arr, int s){
        visited[s] = true;
        prev[s] = -1;
        distance[s] = 0;

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(s);

        while(q.isEmpty() == false){
            int node = q.poll();
            for(int i = 0; i < arr[node].size(); i++){
                int neighbour = arr[node].get(i);
                if(visited[neighbour] == false){
                    prev[neighbour] = node;
                    visited[neighbour] = true;
                    distance[neighbour] = distance[node] + 1;
                    q.offer(neighbour);
                }
            }
        }
    }
}