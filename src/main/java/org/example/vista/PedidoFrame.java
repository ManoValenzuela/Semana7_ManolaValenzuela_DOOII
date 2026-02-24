package org.example.vista;

import org.example.DAO.EntregaDAO;
import org.example.DAO.PedidoDAO;
import org.example.DAO.RepartidorDAO;
import org.example.model.Entrega;
import org.example.model.Pedido;
import org.example.model.Repartidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PedidoFrame extends JFrame {

    private DefaultTableModel modeloTabla;
    private JTable tabla;

    private PedidoDAO dao;
    private RepartidorDAO repartidorDAO;
    private EntregaDAO entregaDAO;

    private JComboBox<Repartidor> comboRepartidores;

    public PedidoFrame() {
        // ✅ Inicializar DAOs
        dao = new PedidoDAO();
        repartidorDAO = new RepartidorDAO();
        entregaDAO = new EntregaDAO();

        setTitle("Gestión de Pedidos");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // ✅ Modelo tabla
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Dirección");
        modeloTabla.addColumn("Tipo");
        modeloTabla.addColumn("Estado");

        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // ✅ Panel inferior

        JPanel panelBotones = new JPanel();

        JButton btnCargar = new JButton("Cargar pedidos");
        JButton btnAgregar = new JButton("Agregar pedido");
        JButton btnEntrega = new JButton("Registrar entrega");

        comboRepartidores = new JComboBox<>();
        panelBotones.add(new JLabel("Repartidor:"));
        panelBotones.add(comboRepartidores);

        panelBotones.add(btnCargar);
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEntrega);

        add(panelBotones, BorderLayout.SOUTH);

        // ✅ Eventos (Cargar, agregar y entrega)
        btnCargar.addActionListener(e -> {
            cargarRepartidores();
            cargarPedidos();
        });
        btnAgregar.addActionListener(e -> agregarPedido());
        btnEntrega.addActionListener(e -> registrarEntrega());

        // ✅ Cargar datos iniciales
        cargarRepartidores();
        cargarPedidos();
    }
    // Método para cargar repartidores
    private void cargarRepartidores() {
        comboRepartidores.removeAllItems();
        List<Repartidor> lista = repartidorDAO.listarTodos();

        for (Repartidor r : lista) {
            comboRepartidores.addItem(r);
        }
    }
    // Método para registrar las entregas
    private void registrarEntrega() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un pedido en la tabla");
            return;
        }

        Object valorId = modeloTabla.getValueAt(fila, 0);
        int idPedido;

        try {
            if (valorId instanceof Integer) idPedido = (Integer) valorId;
            else idPedido = Integer.parseInt(valorId.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No pude leer el ID del pedido");
            return;
        }

        String estadoActual = modeloTabla.getValueAt(fila, 3).toString(); // Columna "Estado"
        if ("ENTREGADO".equalsIgnoreCase(estadoActual)) {
            JOptionPane.showMessageDialog(this, "Este pedido ya está ENTREGADO");
            return;
        }

        Repartidor repartidor = (Repartidor) comboRepartidores.getSelectedItem();
        if (repartidor == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un repartidor");
            return;
        }

        int idRepartidor = repartidor.getId();

        // 1) Registra la entrega
        entregaDAO.guardar(new Entrega(
                idPedido,
                idRepartidor,
                LocalDate.now(),
                LocalTime.now().withNano(0)
        ));

        // 2) Actualiza estado (después de guardar entrega)
        dao.actualizarEstado(idPedido, "EN_REPARTO");

        // 3) Refresca la tabla
        cargarPedidos();

        JOptionPane.showMessageDialog(this, "Entrega registrada ✅");
    }

    //Muestra la lista de pedidos
    private void cargarPedidos() {
        modeloTabla.setRowCount(0);
        List<Pedido> lista = dao.listar();

        for (Pedido p : lista) {
            modeloTabla.addRow(new Object[]{
                    p.getId(),
                    p.getDireccion(),
                    p.getTipo(),
                    p.getEstado()
            });
        }
    }

    //Agregar un pedido

    private void agregarPedido() {
        String direccion = JOptionPane.showInputDialog(this, "Ingrese dirección:");
        if (direccion == null || direccion.isBlank()) return;

        String tipo = JOptionPane.showInputDialog(this, "Ingrese tipo (COMIDA/ENCOMIENDA/EXPRESS):");
        if (tipo == null || tipo.isBlank()) return;

        String estado = JOptionPane.showInputDialog(this, "Ingrese estado (PENDIENTE/EN_REPARTO/ENTREGADO):");
        if (estado == null || estado.isBlank()) return;

        dao.guardar(new Pedido(direccion, tipo.trim().toUpperCase(), estado.trim().toUpperCase()));
        cargarPedidos();
    }
}