import java.io.*;
import java.util.*;

public class C{
    static boolean[] visited;
    static int[] distance;
    static int[] prev;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st1;
        StringTokenizer st2;
        StringTokenizer st3;

        st1 =  new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st1.nextToken());
        int m = Integer.parseInt(st1.nextToken());
        int s = Integer.parseInt(st1.nextToken());
        int d = Integer.parseInt(st1.nextToken());

        st2 =  new StringTokenizer(bf.readLine());
        st3 =  new StringTokenizer(bf.readLine());
        
        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 0; i <= n; i++){
            arr[i] = new ArrayList<>();
        }
        while(0<m--){
            int u = Integer.parseInt(st2.nextToken());
            int v = Integer.parseInt(st3.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        for(int i = 0; i < arr.length; i++){
            Collections.sort(arr[i]);
        }

        visited = new boolean[n+1];
        prev = new int[n+1];
        distance = new int[n+1];
        bfs(arr, s);
        if(visited[d] == true){
            int[] ans = new int[distance[d]+1];
            int temp = d;
            int totalDistance = distance[d];
            for(int i = ans.length-1; i >= 0; i--){
                ans[i] = temp;
                temp = prev[temp];
            }
            pw.println(totalDistance);
            for(int i = 0; i < ans.length; i++){
                pw.print(ans[i] + " ");
            }
        }
        else pw.println(-1);
        pw.flush();
    }
    public static void bfs(ArrayList<Integer>[] arr, int s){
        Queue<Integer> q = new ArrayDeque<>();
        visited[s] = true;
        distance[s] = 0;
        prev[s] = -1;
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