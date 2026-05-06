package com.huffman.ui;

import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.huffman.huffman.HuffmanDecoder;
import com.huffman.huffman.HuffmanEncoder;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Huffman Compressor");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        ImageIcon logo = new ImageIcon(getClass().getResource("/zip.png"));
        Image scaled = logo.getImage()
                .getScaledInstance(64, 64, Image.SCALE_SMOOTH);

        ImageIcon scaledIcon = new ImageIcon(scaled);

        JLabel logoLabel = new JLabel(scaledIcon);
        logoLabel.setHorizontalAlignment(JLabel.CENTER);
        setIconImage(logo.getImage());

        setLocationRelativeTo(null);

        JButton compress = new JButton("Compress");
        JButton decompress = new JButton("Decompress");

        compress.addActionListener(e -> compressFile());
        decompress.addActionListener(e -> decompressFile());

        setLayout(new GridLayout(2, 1, 10, 10));
        add(compress);
        add(decompress);
    }

    private void compressFile() {
        try {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION)
                return;
            File in = fc.getSelectedFile();

            fc.showSaveDialog(this);
            File out = new File(in.getAbsolutePath() + ".mq");

            new HuffmanEncoder().compress(in, out);
            JOptionPane.showMessageDialog(this, "The file has been compressed !");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void decompressFile() {
        try {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION)
                return;
            File in = fc.getSelectedFile();

            File out = new File(in.getAbsolutePath());
            String outfile = out.getName();
            if (outfile.endsWith(".mq")) {
                outfile = outfile.substring(0, outfile.length() - 3);
            }
            File newout = new File(out.getParent(), outfile);
            new HuffmanDecoder().decompress(in, newout);

            JOptionPane.showMessageDialog(this, "Decompressed has been proccessed");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
