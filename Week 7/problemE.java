import java.io.*;
import java.util.*;

public class problemE{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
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

        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));

        long[][] distance = new long[n+1][2];
        long[][] visited = new long[n+1][2];
        for(int i = 0; i < n + 1; i++){
            distance[i][0] = Long.MAX_VALUE;
            distance[i][1] = Long.MAX_VALUE;
        }

        distance[1][0] = 0;
        distance[1][1] = 0;
        pq.offer(new long[]{0, 1, 0});
        pq.offer(new long[]{0, 1, 1});

        while(pq.isEmpty() == false){
            long[] temp = pq.poll();
            int node = (int)temp[1];
            int parity = (int)temp[2];

            if(visited[node][parity] == 1) continue;
            visited[node][parity] = 1;

            for(int i = 0; i < arr[node].size(); i++){
                int neighbor = arr[node].get(i);
                int weight = weights[node].get(i);
                int curParity = weight % 2;

                if(parity == curParity) continue;

                if(distance[neighbor][curParity] > distance[node][parity] + weight){
                    distance[neighbor][curParity] = distance[node][parity] + weight;
                    pq.offer(new long[]{distance[neighbor][curParity], neighbor, curParity});
                }
            }
        }

        long ans = Math.min(distance[n][0], distance[n][1]);   //something

        if(ans == Long.MAX_VALUE) pw.println(-1);
        else pw.println(ans);

        pw.flush();
    }
}