import java.io.*;
import java.util.*;

public class problemG{
    public static void main(String[] args)throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        int tests = Integer.parseInt(bf.readLine());
        while(0<tests--){
            st = new StringTokenizer(bf.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int[] u = new int[m];
            int[] v = new int[m];
            long[] w = new long[m];

            for(int i = 0; i < m; i++){
                st = new StringTokenizer(bf.readLine());
                u[i] = Integer.parseInt(st.nextToken());
                v[i] = Integer.parseInt(st.nextToken());
                w[i] = Long.parseLong(st.nextToken());
            }

            long[] distance = new long[n+1];
            for(int i = 1; i < n+1; i++) distance[i] = Long.MAX_VALUE;
            distance[1] = 0;

            for(int j = 0; j < n-1; j++){
                boolean flag = false;

                for(int i = 0; i < m; i++){
                    if(distance[u[i]] != Long.MAX_VALUE && distance[u[i]] + w[i] < distance[v[i]]){
                        distance[v[i]] = distance[u[i]] + w[i];
                        flag = true;
                    }
                }

                if(flag == false) break;
            }

            pw.println(distance[n]);
        }

        pw.flush();
    }
}