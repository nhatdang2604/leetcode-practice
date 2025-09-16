package com.nhatdang2604.problem_421;

import java.util.Arrays;

public class Trie {

    private Node root;

    public Trie(int[] nums) {
        root = new Node();
        for(int num: nums) {
            addDec(num);
        }
    }

    public int getTheMostInvertOf(int num) {
        int inversion = 0;
        Node iter = root;
        for (int i = 30; i >= 0; --i) {
            int binAtIth = (num >> i) & 1;
            inversion <<= 1;
            if (iter.children[1 - binAtIth] != null) {
                inversion |= (1 - binAtIth);
                iter = iter.children[(1 - binAtIth)];
            } else if (iter.children[binAtIth] != null) {
                inversion |= binAtIth;
                iter = iter.children[binAtIth];
            } else {
                inversion >>= 1;
            }
        }

        return inversion;
    }

    private void addDec(int dec) {        
        Node iterator = root;        
        for (int i = 30; i >= 0; --i) {
            int binAtIth = (dec >> i) & 1;
            iterator = iterator.addBin(binAtIth);
        }
    }

    class Node {
        Node[] children; // Only accept 0 or 1 (binary)

        Node() {
            children = new Node[2];
            Arrays.fill(children, null);
        }

        Node addBin(int bin) {
            Node node = children[bin];
            if (node == null) {
                node = new Node();
            }
            children[bin] = node;

            return node;
        }
    }
}