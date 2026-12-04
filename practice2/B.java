import java.io.*;
import java.util.*;
public class B{
    static PrintWriter pw;
    static boolean[] visited;
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        pw = new PrintWriter(System.out);
        StringTokenizer st1;
        StringTokenizer st2;

        st1 = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st1.nextToken());
        int m = Integer.parseInt(st1.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[n+1];
        for(int i = 1; i < arr.length; i++){
            arr[i] = new ArrayList<>();
        }

        st1 = new StringTokenizer(bf.readLine());
        st2 = new StringTokenizer(bf.readLine());
        while(0<m--){
            int u = Integer.parseInt(st1.nextToken());
            int v = Integer.parseInt(st2.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }
        visited = new boolean[n+1];
        dfs(arr, 1);
    }
    public static void dfs(ArrayList<Integer>[] arr, int s){
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(s);

        while(stack.isEmpty() == false){
            int node = stack.pop();
            if(visited[node] == true) continue;
            visited[node] = true;
            pw.print(node + " ");
            for(int i = 0; i < arr[node].size(); i++){
                int neighbor = arr[node].get(i);
                if(visited[neighbor] == false){
                    stack.push(neighbor);
                }
            }
        }
        pw.flush();
    }
}