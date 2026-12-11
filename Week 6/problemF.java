import java.io.*;
import java.util.*;

public class problemF {
    public static void main(String[] args) throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int n = Integer.parseInt(bf.readLine());
        int max = 0;
        String[] words = new String[n];
        boolean[] present = new boolean[26];
        for(int i = 0; i < n; i++){
            String input = bf.readLine();
            words[i] = input;
            for(int j = 0; j < input.length(); j++){
                int temp = input.charAt(j) - 'a';
                if(present[temp] != true){
                    present[temp] = true;
                    max++;
                }
            }
        }

        int[] inDegree = new int[26];
        ArrayList<Integer>[] arr = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            arr[i] = new ArrayList<>();
        }

        for(int i = 0; i < n - 1; i++){
            String first = words[i];
            String second = words[i+1];
            int len = Math.min(first.length(), second.length());

            int j = 0;
            while(j < len && first.charAt(j) == second.charAt(j)) j++;
            if(j == len){
                if(first.length() > second.length()){
                    pw.println(-1);
                    pw.flush();
                    return;
                }
            }
            else{
                int u = first.charAt(j) - 'a';
                int v = second.charAt(j) - 'a';
                arr[u].add(v);
                inDegree[v]++;
            }
        }


        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for (int i = 0; i < 26; i++) {
            if (present[i] && inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        char[] ans = new char[max];
        int count = 0;
        while(queue.isEmpty() == false){
            int node = queue.poll();
            ans[count++] = (char)(node + 'a');
            for(int i = 0; i < arr[node].size(); i++){
                int neighbor = arr[node].get(i);
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        if (count < max) {
            pw.println(-1);
        } else {
            for(int i = 0; i < ans.length; i++){
                pw.print(ans[i] + " ");
            }
        }


        pw.flush();
    }
}