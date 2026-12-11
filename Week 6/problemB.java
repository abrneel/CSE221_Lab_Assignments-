import java.io.*;
import java.util.*;
public class problemB{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
 
        st = new StringTokenizer(bf.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 0; i <= N; i++){
            arr[i] = new ArrayList<>();
        }

        while(0<M--){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        int[] color = new int[N+1];
        
        Queue<Integer> q = new ArrayDeque<>();
        int max = 0;
        for(int x = 1; x <= N; x++){
            if(color[x] != 0) continue;

            int red = 0;
            int blue = 0;
            color[x] = 1;
            q.offer(x);

            while(q.isEmpty() == false){
                int node = q.poll();
                if(color[node] == 1) red++;
                else blue++;

                for(int i = 0; i < arr[node].size(); i++){
                    int neighbor = arr[node].get(i);

                    if(color[neighbor] != 0) continue;
                    color[neighbor] = -color[node];
                    q.offer(neighbor);
                }
            }
            if(red>blue) max += red;
            else max += blue;
        }
        pw.println(max);
        pw.flush();
    }
}