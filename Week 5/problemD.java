import java.io.*;
import java.util.*;

public class problemD{
    public static int[] prev;
    public static int[] distance;
    public static boolean[] visited;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st1;
        StringTokenizer st2;


        st1 =  new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st1.nextToken());
        int m = Integer.parseInt(st1.nextToken());
        int s = Integer.parseInt(st1.nextToken());
        int d = Integer.parseInt(st1.nextToken());
        int k = Integer.parseInt(st1.nextToken());
        
        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 0; i <= n; i++){
            arr[i] = new ArrayList<>();
        }
        while(0<m--){
            st2 =  new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st2.nextToken());
            int v = Integer.parseInt(st2.nextToken());
            arr[u].add(v);
        }
        for(int i = 0; i <= n; i++){
            Collections.sort(arr[i]);
        }

        int totalDistance = 0;
        bfs(arr, s, n);
        if(visited[k] == false) pw.println(-1);
        else{
            totalDistance += distance[k];
            int[] ans1 = new int[distance[k] + 1];
            int temp1 = k;
            for(int i = ans1.length - 1; i >= 0; i--){
                ans1[i] = temp1;
                temp1 = prev[temp1];
            }

            bfs(arr, k, n);
            if(visited[d] == false) pw.println(-1);
            else{
                totalDistance += distance[d];
                pw.println(totalDistance);
                int[] ans2 = new int[distance[d] + 1];
                int temp2 = d;
                for(int i = ans2.length - 1; i >= 0; i--){
                ans2[i] = temp2;
                temp2 = prev[temp2];
                }

                for(int i = 0; i < ans1.length; i++){
                    pw.print(ans1[i] + " ");
                }
                for(int i = 1; i < ans2.length; i++){
                    pw.print(ans2[i] + " ");
                }
            }
        }
        pw.flush();
        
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