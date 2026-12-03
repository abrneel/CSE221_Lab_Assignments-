import java.io.*;
import java.util.*;

public class problemG{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 1; i <= n; i++){
            arr[i] = new ArrayList<>();
        }

        int[] inDegree = new int[n+1];
        while(0<m--){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            inDegree[v]++;
        }
        
        //main part kahn's algo
        Queue<Integer> q = new ArrayDeque<>();
            for(int i = 1; i <= n; i++){
            if(inDegree[i] == 0){
                q.offer(i);
            }
        }

        int processed = 0;
        while(q.isEmpty() == false){
            int node = q.poll();
            processed++;
            for(int i = 0; i < arr[node].size(); i++){
                int neighbour = arr[node].get(i);
                inDegree[neighbour]--;
                if(inDegree[neighbour] == 0){
                    q.offer(neighbour);

                }
            }
        }

        if(processed<n) pw.println("YES");
        else pw.println("NO");

        pw.flush();
    }
}