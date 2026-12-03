import java.io.*;
import java.util.*;
public class problemA{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int tests = M;
        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 1; i <= N; i++){
            arr[i] = new ArrayList<>();
        }

        while(0<tests--){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        boolean[] visited = new boolean[N+1];
        Queue<Integer> q = new ArrayDeque<>();

        visited[1] = true;
        q.offer(1);

        while(!q.isEmpty()){
            int cur = q.poll();
            pw.print(cur + " ");

            for(int i = 0; i < arr[cur].size(); i++){
                int curNeighbor = arr[cur].get(i);
                if(visited[curNeighbor] == false){
                    visited[curNeighbor] = true;
                    q.offer(curNeighbor);
                }
            }
        }

        pw.flush();
    }
}