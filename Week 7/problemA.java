import java.io.*;
import java.util.*;

public class problemA{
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

        StringTokenizer st1 = new StringTokenizer(bf.readLine());
        StringTokenizer st2 = new StringTokenizer(bf.readLine());
        StringTokenizer st3 = new StringTokenizer(bf.readLine());

        for(int i = 0; i < m; i++){
            u[i] = Integer.parseInt(st1.nextToken());
            v[i] = Integer.parseInt(st2.nextToken());
            w[i] = Integer.parseInt(st3.nextToken());
        }

        ArrayList<Integer>[] arr = new ArrayList[n+1];
        ArrayList<Integer>[] weights = new ArrayList[n+1];
        for(int i = 0; i < n+1; i++){
            arr[i] = new ArrayList<>();
            weights[i] = new ArrayList<>();
        }
        for(int i = 0; i < m; i++){
            arr[u[i]].add(v[i]);
            weights[u[i]].add(w[i]);
        }

        PriorityQueue<long[]> pq = new PriorityQueue<>((x,y) -> Long.compare(x[0],y[0])); //explain

        int[] visited = new int[n+1];
        int[] parent = new int[n+1];
        long[] distance = new long[n+1];
        for(int i = 0; i < n+1; i++){
            parent[i] = -1;
            distance[i] = Long.MAX_VALUE;
        }

        parent[s] = -1;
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
                    parent[neighbor] = node;
                    pq.offer(new long[]{distance[neighbor], neighbor});
                }
            }
        }

        if(distance[d] == Long.MAX_VALUE) pw.println(-1);
        else{
            pw.println(distance[d]);
            Deque<Integer> stack = new ArrayDeque<>();
            int cur = d;
            while(cur != -1){
                stack.push(cur);
                cur = parent[cur];
            }
            while(stack.isEmpty() == false){
                pw.print(stack.pop() + " ");
            }
        }
        pw.flush();
    }
}