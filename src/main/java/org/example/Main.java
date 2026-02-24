package org.example;

import org.example.vista.PedidoFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PedidoFrame().setVisible(true));
    }
}