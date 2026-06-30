package com.Jay;
import java.util.*;

public class Q12_Backtracking {
	static int[] a = {2, 3, 7, 8, 10};
    static ArrayList<Integer> ans = new ArrayList<>();

    static boolean solve(int i, int sum) {
        if (sum == 11)
            return true;
        if (i == a.length || sum > 11)
            return false;

        ans.add(a[i]);
        if (solve(i + 1, sum + a[i]))
            return true;

        ans.remove(ans.size() - 1);

        return solve(i + 1, sum);
    }

    public static void main(String[] args) {
        if (solve(0, 0))
            System.out.println(ans);
        else
            System.out.println("No Subset");
    }

}
