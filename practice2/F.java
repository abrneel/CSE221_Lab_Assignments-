import java.io.*;
import java.util.*;
public class F{
    static int count;
    static int[] counter;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        
        st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 0; i < arr.length; i++){
            arr[i] = new ArrayList<>();
        }

        while(0<m--){
            st = new StringTokenizer(bf.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        count = 1;
        counter = new int[n+1];
        for(int i = 1; i <arr.length; i++){
            if(counter[i] == 0){
                bfs(arr, i);
                count++;
            }
        }
        while(0<q--){
            st = new StringTokenizer(bf.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            if(counter[x] == counter[y]) pw.println("YES");
            else pw.println("NO");
        }
        pw.flush();
    }
    public static void bfs(ArrayList<Integer>[] arr, int s){
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(s);
        counter[s] = count;

        while(q.isEmpty() == false){
            int node = q.poll();
            for(int i = 0; i < arr[node].size(); i++){
                int neighbour = arr[node].get(i);
                if(counter[neighbour] == 0){
                    counter[neighbour] = count;
                    q.offer(neighbour);
                }
            }
        }
    }
}