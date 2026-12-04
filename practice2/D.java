import java.io.*;
import java.util.*;

public class D{
    static boolean[] visited;
    static int[] prev;
    static int[] distance;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        
        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 0; i < arr.length; i++){
            arr[i] = new ArrayList<>();
        }

        while(0<m--){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
        }
        for(int i = 0; i < arr.length; i++){
            Collections.sort(arr[i]);
        }

        int totalDistance = 0;
        bfs(arr, s, n);
        totalDistance += distance[k];
        if(visited[k] == true){
            int[] arr1 = new int[distance[k]+1];
            int temp1 = k;
            for(int i = 0; i < arr1.length; i++){
                arr1[arr1.length - i - 1] = temp1;
                temp1 = prev[temp1];
            }
            //save it in a array
            bfs(arr, k, n);
            totalDistance += distance[d];
            if(visited[d] == true){
                int[] arr2 = new int[distance[d]+1];
                int temp2 = d;
                for(int i = 0; i < arr2.length; i++){
                    arr2[arr2.length - i - 1] = temp2;
                    temp2 = prev[temp2];
                }
                pw.println(totalDistance);
                for(int i = 0; i < arr1.length - 1; i++){
                    pw.print(arr1[i] + " ");
                }
                for(int i = 0; i < arr2.length; i++){
                    pw.print(arr2[i] + " ");
                }
            }
            else pw.println(-1);
        }
        else pw.println(-1);
        pw.flush();
    }
    public static void bfs(ArrayList<Integer>[] arr, int s, int n){
        visited = new boolean[n+1];
        prev = new int[n+1];
        distance = new int[n+1];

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
                    visited[neighbour] = true;
                    prev[neighbour] = node;
                    distance[neighbour] = distance[node] + 1;
                    q.offer(neighbour);
                }
            }
        }
    }
}