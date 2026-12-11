import java.io.*;
import java.util.*;

public class problemH {
    public static void main(String[] args) throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        st = new StringTokenizer(bf.readLine());
        int S = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int n = Integer.parseInt(bf.readLine());
        boolean[] forbiden = new boolean[10000];
        int[] distance = new int[10000];
        for(int i = 0; i < 10000; i++){
            distance[i] = -1;
        }
        while(0<n--){
            int input = Integer.parseInt(bf.readLine());
            forbiden[input] = true;
        }
        if(forbiden[C] == true) {
            pw.println(-1);
        }
        else{
            Queue<Integer> q = new ArrayDeque<>();
            distance[S] = 0;
            q.offer(S);

            while(q.isEmpty() == false){
                int node = q.poll();
                int[] d = new int[4];
                d[0] = node / 1000;
                d[1] = (node / 100) % 10;
                d[2] = (node / 10) % 10;
                d[3] =  node % 10;
                for(int i = 0; i <= 3; i += 1){
                    int temp = d[i];

                    d[i] = (temp+1)%10;
                    int up = d[0] * 1000 + d[1] * 100 + d[2] * 10 + d[3];

                    d[i] = (temp+9)%10;
                    int down = d[0] * 1000 + d[1] * 100 + d[2] * 10 + d[3];

                    d[i] = temp;

                    if(forbiden[up] == false && distance[up] == -1){
                        distance[up] = distance[node] + 1;
                        q.offer(up);
                    }
                    if(forbiden[down] == false && distance[down] == -1){
                        distance[down] = distance[node] + 1;
                        q.offer(down);
                    }
                }
            }
            pw.println(distance[C]);
        }
        pw.flush();
    }
}