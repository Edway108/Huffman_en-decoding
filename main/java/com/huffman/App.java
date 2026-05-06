package com.huffman;

import javax.swing.SwingUtilities;

import com.huffman.ui.MainFrame;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}





