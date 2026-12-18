import java.io.*;
import java.util.*;

public class problemD{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        
        long[] weight = new long[n+1];
        ArrayList<Integer>[] arr = new ArrayList[n+1];
        st = new StringTokenizer(bf.readLine());
        for(int i = 1; i < n + 1; i++){
            weight[i] = Long.parseLong(st.nextToken());
            arr[i] = new ArrayList<>();
        }
        for(int i = 0; i < m; i++){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
        }

        int[] visited = new int[n+1];
        long[] distance = new long[n+1];
        for(int i = 0; i < n+1; i++){
            distance[i] = Long.MAX_VALUE;
        }

        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        distance[s] = weight[s];
        pq.offer(new long[]{distance[s], s});

        while(pq.isEmpty() == false){
            long[] temp = pq.poll();
            int node = (int)temp[1];
            
            if(visited[node] == 1) continue;
            visited[node] = 1;

            for(int i = 0; i < arr[node].size(); i++){
                int neighbor = arr[node].get(i);

                if(distance[neighbor] > distance[node] + weight[neighbor]){
                    distance[neighbor] = weight[neighbor] + distance[node];
                    pq.offer(new long[]{distance[neighbor], neighbor});
                }
            }
        }

        if(distance[d] == Long.MAX_VALUE) pw.println(-1);
        else pw.println(distance[d]);

        pw.flush();
    }
}