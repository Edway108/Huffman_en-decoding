package com.huffman.huffman;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.PriorityQueue;

public class HuffmanDecoder {

    public void decompress(File input, File output) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(input))) {

            byte[] magic = new byte[4];
            in.readFully(magic);
            if (!new String(magic).equals("HUFF"))
                throw new IOException("Invalid file format");

            int[] freq = new int[256];
            for (int i = 0; i < 256; i++)
                freq[i] = in.readInt();

            int padding = in.readByte();

            HuffmanNode root = buildTree(freq);

            ByteArrayOutputStream decoded = new ByteArrayOutputStream();
            HuffmanNode cur = root;

            while (in.available() > 0) {
                int b = in.readUnsignedByte();
                String bits = String.format("%8s", Integer.toBinaryString(b))
                        .replace(' ', '0');

                if (in.available() == 0)
                    bits = bits.substring(0, 8 - padding);

                for (char bit : bits.toCharArray()) {
                    cur = (bit == '0') ? cur.left : cur.right;
                    if (cur.isLeaf()) {
                        decoded.write(cur.byteValue);
                        cur = root;
                    }
                }
            }

            try (FileOutputStream fos = new FileOutputStream(output)) {
                fos.write(decoded.toByteArray());
            }
        }
    }

    private HuffmanNode buildTree(int[] freq) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        for (int i = 0; i < 256; i++)
            if (freq[i] > 0)
                pq.add(new HuffmanNode(i, freq[i]));

        while (pq.size() > 1) {
            HuffmanNode a = pq.poll();
            HuffmanNode b = pq.poll();
            HuffmanNode parent = new HuffmanNode(-1, a.freq + b.freq);
            parent.left = a;
            parent.right = b;
            pq.add(parent);
        }
        return pq.poll();
    }
}
