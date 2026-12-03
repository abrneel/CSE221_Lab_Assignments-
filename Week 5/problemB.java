import java.io.*;
import java.util.*;
public class problemB{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        StringTokenizer st1;
        StringTokenizer st2;

        st = new StringTokenizer(bf.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int tests = M;

        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 1; i <= N; i++){
            arr[i] = new ArrayList<>();
        }

        st1 = new StringTokenizer(bf.readLine());
        st2 = new StringTokenizer(bf.readLine());

        while(0<tests--){
            int u = Integer.parseInt(st1.nextToken());
            int v = Integer.parseInt(st2.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }
        
        boolean[] visited = new boolean[N+1];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);

        while(!stack.isEmpty()){
            int cur = stack.pop();

            if(visited[cur] == false){
                pw.print(cur + " ");
                visited[cur] = true;

                for(int i = 0; i < arr[cur].size(); i++){
                    int curNeighbor = arr[cur].get(i);
                    if(visited[curNeighbor] == false){
                        stack.push(curNeighbor);
                    }
                }
            }
        }
        pw.flush();
    }
    
}