import java.io.*;
import java.util.*;

public class problemE {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            arr[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        int[] distance = new int[n+1];
        for (int i = 1; i <= n; i++) {
            distance[i] = -1;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        st = new StringTokenizer(br.readLine());
        while(0<s--){
            int temp = Integer.parseInt(st.nextToken());
            queue.offer(temp);
            distance[temp] = 0;
        }
        
        while(queue.isEmpty() == false){
            int node = queue.poll();
            for(int i = 0; i < arr[node].size(); i++){
                int neighbor =  arr[node].get(i);
                if(distance[neighbor] == -1){
                    distance[neighbor] = distance[node] + 1;
                    queue.offer(neighbor);
                }
            }
        }

        st = new StringTokenizer(br.readLine());
        while(0<q--){
            int temp = Integer.parseInt(st.nextToken());
            pw.print(distance[temp] + " ");
        }

        pw.flush();
    }
}