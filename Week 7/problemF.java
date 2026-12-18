import java.io.*;
import java.util.*;

public class problemF{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        int[] u = new int[m];
        int[] v = new int[m];
        int[] w = new int[m];

        for(int i = 0; i < m; i++){
            st = new StringTokenizer(bf.readLine());
            u[i] = Integer.parseInt(st.nextToken());
            v[i] = Integer.parseInt(st.nextToken());
            w[i] = Integer.parseInt(st.nextToken());
        }
        ArrayList<Integer>[] arr = new ArrayList[n+1];
        ArrayList<Integer>[] weights = new ArrayList[n+1];
        for(int i = 1; i < n+1; i++){
            arr[i] = new ArrayList<>();
            weights[i] = new ArrayList<>();
        }
        for(int i = 0; i < m; i++){
            arr[u[i]].add(v[i]);
            weights[u[i]].add(w[i]);
            arr[v[i]].add(u[i]);
            weights[v[i]].add(w[i]);
        }

        long[] sourceDistance = dijkstra(arr, weights, s, n);
        long[] destinationDistance = dijkstra(arr, weights, d, n);

        long shortest = sourceDistance[d];
        if(shortest == Long.MAX_VALUE){
            pw.println(-1);
        }
        else{
            long ans = Long.MAX_VALUE;
            for(int i = 1; i < n+1; i++){
                if(sourceDistance[i] == Long.MAX_VALUE) continue;

                for(int j = 0; j < arr[i].size(); j++){
                    int neighbor = arr[i].get(j);
                    int weight = weights[i].get(j);

                    if(destinationDistance[neighbor] == Long.MAX_VALUE) continue;

                    long pathDistance = sourceDistance[i] + weight + destinationDistance[neighbor];
                    if(pathDistance > shortest && pathDistance < ans) ans = pathDistance;
                }
            }
            if(ans == Long.MAX_VALUE) pw.println(-1);
            else pw.println(ans);
        }
        pw.flush();
    }

    public static long[] dijkstra(ArrayList<Integer>[] arr, ArrayList<Integer>[] weights, int s, int n){
        PriorityQueue<long[]> pq = new PriorityQueue<>((x,y) -> Long.compare(x[0],y[0])); //explain
        
        int[] visited = new int[n+1];
        long[] distance = new long[n+1];
        for(int i = 0; i < n+1; i++){
            distance[i] = Long.MAX_VALUE;
        }

        distance[s] = 0;
        pq.offer(new long[]{distance[s], s});

        while(pq.isEmpty() == false){
            long[] temp = pq.poll();
            int node = (int) temp[1];

            if(visited[node] == 1) continue;
            visited[node] = 1;

            for(int i = 0; i < arr[node].size(); i++){
                int neighbor = arr[node].get(i);
                int neighborWeight = weights[node].get(i);

                if(distance[neighbor] > distance[node] + neighborWeight){
                    distance[neighbor] = distance[node] + neighborWeight;
                    pq.offer(new long[]{distance[neighbor], neighbor});
                }
            }
        }
        return distance;
    }
}