package com.huffman.huffman;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanEncoder {

    private Map<Integer, String> codeMap = new HashMap<>();
// to bytevalue to huffman code (bit string)
// faster to search
    public void compress(File input, File output) throws IOException {
        byte[] data = Files.readAllBytes(input.toPath());
        //read file and save it in a byte array, huffman need to know all the data , freq

        // 1. Frequency table
        int[] freq = new int[256];
        for (byte b : data)
            //cause in java byte run from -128->127 so turn it to 0-255 to store in arrray
            freq[b & 0xFF]++;//update freq of that

        // 2. Build Huffman Tree
        HuffmanNode root = buildTree(freq);
        //receive the frequrency table give back root of  tree
        // 3. Generate codes
        buildCodeMap(root, "");

        // 4. Encode to bit string
        StringBuilder bits = new StringBuilder();
        for (byte b : data) {
            bits.append(codeMap.get(b & 0xFF));
        }

        // 5. Write file
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(output))) {
            // Magic
            out.writeBytes("HUFF");

            // Frequency table
            for (int f : freq)
                out.writeInt(f);

            // Padding
            int padding = (8 - bits.length() % 8) % 8;
            out.writeByte(padding);
            bits.append("0".repeat(padding));

            // Write compressed data
            for (int i = 0; i < bits.length(); i += 8) {
                int b = Integer.parseInt(bits.substring(i, i + 8), 2);
                out.writeByte(b);
            }
        }
    }

    private HuffmanNode buildTree(int[] freq) {
        //output the root of Huffman tree
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        //why dont we use array then (O(n)) and pq (log n)) cause Huffman need to take min many times 
        //when it implements comaparable then pq know to compare freq
        for (int i = 0; i < 256; i++) {//read all the possible byte 
            if (freq[i] > 0)//just create Node where it has the real byte 
                pq.add(new HuffmanNode(i, freq[i]));//this one is leafnode
        }

        while (pq.size() > 1) {
            HuffmanNode a = pq.poll();//take the smallest 1 then delete out of pq
            HuffmanNode b = pq.poll();
            HuffmanNode parent = new HuffmanNode(-1, a.freq + b.freq);//make a parentnode then sumup the  freq 
            parent.left = a;
            parent.right = b;
            pq.add(parent);// which make the node in pq decrease
        }
        return pq.poll();// until it has onlt 1 node  then that one is root
    }

    private void buildCodeMap(HuffmanNode node, String code) {// take in the node and code
        if (node == null)
            return;// if it is end of node , stop
        if (node.isLeaf()) {
            codeMap.put(node.byteValue, code);//if it is leaf , real byte then save it to the map
            return;
        }
        buildCodeMap(node.left, code + "0");// decide left node iss 0
        buildCodeMap(node.right, code + "1");// and right is 1
    }
}
