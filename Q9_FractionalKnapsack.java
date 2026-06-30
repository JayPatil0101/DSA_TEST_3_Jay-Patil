package com.Jay;

import java.util.*;

class Item {
    int value, weight;
    double ratio;

    Item(int v, int w) {
        value = v;
        weight = w;
        ratio = (double) v / w;
    }
}

public class Q9_FractionalKnapsack {
	public static void main(String[] args) {
        Item[] items = {
            new Item(60, 10),
            new Item(100, 20),
            new Item(120, 30)
        };

        int W = 50;

        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double total = 0;

        for (Item i : items) {
            if (W >= i.weight) {
                total += i.value;
                W -= i.weight;
            } else {
                total += i.ratio * W;
                break;
            }
        }

        System.out.println(total);
    }

}
