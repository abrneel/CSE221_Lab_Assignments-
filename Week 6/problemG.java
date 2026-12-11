import java.io.*;
import java.util.*;

public class problemG {
    static boolean[] visited;
    public static void main(String[] args) throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int n = Integer.parseInt(st.nextToken());
        String A = st.nextToken();
        String B = st.nextToken();

        if(A.equals(B)){
            pw.println("YES");
        }
        else{
            ArrayList<Integer>[] arr = new ArrayList[26];
            for (int i = 0; i < 26; i++) {
                arr[i] = new ArrayList<>();
            }

            while(0<n--){
                String input = bf.readLine();
                int first = input.charAt(0) - 'A';
                int last = input.charAt(input.length() - 1) - 'A';
                arr[first].add(last);
            }
            int s = A.charAt(A.length() - 1) - 'A';
            int d = B.charAt(0) - 'A';

            visited = new boolean[26];
            visited[s] = true;
            Queue<Integer> queue = new ArrayDeque<>();
            queue.offer(s);

            while(queue.isEmpty() == false){
                int node = queue.poll();
                for(int i = 0; i < arr[node].size(); i++){
                    int neighbor = arr[node].get(i);
                    if(visited[neighbor] == false){
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
            if(visited[d] == true) pw.println("YES");
            else pw.println("NO");
        }
        pw.flush();
    }
}