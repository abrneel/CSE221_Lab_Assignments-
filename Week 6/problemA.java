import java.io.*;
import java.util.*;
public class problemA{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
 
        int tests = Integer.parseInt(bf.readLine());

        while(0<tests--){
            st = new StringTokenizer(bf.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            int[] inDegree = new int[N+1];
            ArrayList<Integer>[] arr = new ArrayList[N+1];
            for(int i = 0; i <= N; i++){
                arr[i] = new ArrayList<>();
            }

            while(0<M--){
                st = new StringTokenizer(bf.readLine());
                int A = Integer.parseInt(st.nextToken());
                int B = Integer.parseInt(st.nextToken());
                arr[A].add(B);
                inDegree[B]++;
            }

            Queue<Integer> q = new ArrayDeque<>();

            for(int i = 1; i < arr.length; i++){
                if(inDegree[i] == 0){
                    q.offer(i);
                }
            }

            ArrayList<Integer> ans = new ArrayList<>();
            while(q.isEmpty() == false){
                int node = q.poll();
                ans.add(node);
                for(int i = 0; i < arr[node].size(); i++){
                    int neighbor = arr[node].get(i);
                    inDegree[neighbor]--;
                    if(inDegree[neighbor] == 0){
                        q.offer(neighbor);
                    }
                }
            }
            if(ans.size() == N){
                for(int i = 0; i < ans.size(); i++){
                    pw.print(ans.get(i) + " ");
                }
            }
            else pw.println(-1);
        }

        pw.flush();
    }
    
}