package com.huffman.huffman;

public class HuffmanNode implements Comparable<HuffmanNode> {
    public int byteValue; // ( instead of byte)
    public int freq;
    public HuffmanNode left, right;

    public HuffmanNode(int byteValue, int freq) {
        this.byteValue = byteValue;
        this.freq = freq;
        // to create a new node with new byte and freq
    }

    public boolean isLeaf() {
        return left == null && right == null;
        // is  empty when itcomes to final 
        // is a node wwhcih have the real byte ( not th intermediate ,no child)
    }

    @Override
    public int compareTo(HuffmanNode o) {
        return this.freq - o.freq;
    }
}
