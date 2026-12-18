import java.io.*;
import java.util.*;
 
public class problemD{
    static boolean[] visited;
    static int[] prev;
    static int[] distance;
    static int N;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in)); 
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        
        int a = -1;
        int b = -1;
        int c = -1;
        
        N = Integer.parseInt(bf.readLine());
        int tests = N-1;
        
        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 1; i < arr.length; i++){
            arr[i] = new ArrayList<>();
        }
        
        while(0<tests--){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }
        
        bfs(arr, 1);
        int tempIndex = -1;
        int tempDis = -1;
        for(int i = 1; i <= N; i++){
            if(distance[i] > tempDis){
                tempDis = distance[i];
                tempIndex = i;
            }
        }
        a = tempIndex;
        bfs(arr, tempIndex);
        tempIndex = -1;
        tempDis = -1;
        for(int i = 1; i <= N; i++){
            if(distance[i] > tempDis){
                tempDis = distance[i];
                tempIndex = i;
            }
        }
        b = tempIndex;
        c = tempDis;
        
        pw.println(c);
        pw.println(a + " " + b);
        pw.flush();
    }
    public static void bfs(ArrayList<Integer>[] arr, int s){
        distance = new int[N+1];
        prev = new int[N+1];
        visited = new boolean[N+1];
        
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(s);
        visited[s] = true;
        prev[s] = -1;
        distance[s] = 0;
        
        while(q.isEmpty() == false){
            int node = q.poll();
            for(int i = 0; i < arr[node].size(); i++){
                int neighbor = arr[node].get(i);
                if(visited[neighbor] == true) continue;
                visited[neighbor] = true;
                prev[neighbor] = node;
                distance[neighbor] = distance[node] + 1;
                q.offer(neighbor);
            }
        }
    }
}