import java.io.*;
import java.util.*;

public class problemC{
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
        for(int i = 0; i <= n; i++){
            Collections.sort(arr[i]);
        }
        
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n+1];
        visited[s] = true;
        int[] prev = new int[n+1];
        prev[s] = -1;
        int[] distance = new int[n+1];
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

        if(visited[d] == false){
            pw.println(-1);
        }
        else{
            pw.println(distance[d]);
            int[] ans = new int[distance[d] + 1];
            int temp = d;
            for(int i = ans.length - 1; i >= 0; i--){
                ans[i] = temp;
                temp = prev[temp];
            }
            for(int i = 0; i < ans.length; i++){
                pw.print(ans[i] + " ");
            }
        }
        pw.flush();
    }
}