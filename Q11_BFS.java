package com.Jay;
import java.util.*;

public class Q11_BFS {
	public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> g = new ArrayList<>();

        for (int i = 0; i < 5; i++)
            g.add(new ArrayList<>());

        g.get(0).add(1);
        g.get(0).add(2);
        g.get(1).add(3);
        g.get(2).add(4);

        boolean[] visited = new boolean[5];
        Queue<Integer> q = new LinkedList<>();

        visited[0] = true;
        q.add(0);

        while (!q.isEmpty()) {
            int u = q.poll();
            System.out.print(u + " ");

            for (int v : g.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    q.add(v);
                }
            }
        }
    }

}
